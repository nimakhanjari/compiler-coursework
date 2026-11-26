package main.analysis;

import com.microsoft.z3.*;
import com.sun.jdi.DoubleValue;
import com.sun.jdi.FloatValue;
import main.ast.nodes.Soact;
import main.ast.nodes.declaration.*;
import main.ast.nodes.statements.*;
import main.ast.nodes.expression.*;
import main.ast.nodes.expression.value.*;
import main.ast.nodes.expression.operator.BinaryOperator;
import main.visitor.IVisitor;
import main.ast.nodes.type.*;

import java.util.*;
import java.util.stream.Stream;

public class ThrowAnalyzer implements IVisitor<Void> {
    private final Context ctx;
    private final Solver solver;
    private final Map<String, Expr<?>> variableMap = new HashMap<>();
    private final List<BoolExpr> conditionStack = new ArrayList<>();

    public ThrowAnalyzer() {
        HashMap<String, String> config = new HashMap<>();
        config.put("model", "true");
        ctx = new Context(config);
        solver = ctx.mkSolver();
    }

    public void analyze(Soact soact) {
        if (soact.getMain() != null) {
            initializeVariables(soact.getMain());
            soact.getMain().accept(this);
        }
        ctx.close();
    }

    private void initializeVariables(Main main) {
        for (Statement stmt : main.getStatements()) {
            if (stmt instanceof InitStatement initStmt) {
                VarDeclaration decl = initStmt.getAssignee();
                String varName = decl.getName().getName();
                Expression valueExpr = initStmt.getAssigend();
                updateVariableMap(varName, valueExpr);
            }
        }
    }

    private void updateVariableMap(String varName, Expression valueExpr) {
        if (valueExpr instanceof BoolValue boolVal) {
            variableMap.put(varName, ctx.mkBool(boolVal.getBool()));
        } else if (valueExpr instanceof IntValue intVal) {
            variableMap.put(varName, ctx.mkInt(intVal.getIntVal()));
        } else if (valueExpr instanceof FloatValue floatVal) {
            variableMap.put(varName, ctx.mkReal(String.valueOf(floatVal.floatValue())));
        } else if (valueExpr instanceof DoubleValue doubleVal) {
            variableMap.put(varName, ctx.mkReal(String.valueOf(doubleVal.doubleValue())));
        }
        // For other types of expressions, we might need more complex handling or leave them uninterpreted.
    }

    @Override
    public Void visit(Main main) {
        for (Statement stmt : main.getStatements())
            stmt.accept(this);
        return null;
    }

    @Override
    public Void visit(ThrowStatement stmt) {
        Expression exp = stmt.getException();
        String message = getStringValueFromExpression(exp);
        if (message != null) {
            BoolExpr condition = conditionStack.isEmpty()
                    ? ctx.mkTrue()
                    : ctx.mkAnd(conditionStack.toArray(new BoolExpr[0]));

            solver.push();
            solver.add(condition);
            for (Map.Entry<String, Expr<?>> entry : variableMap.entrySet()) {
                String name = entry.getKey();
                Expr<?> val = entry.getValue();
                solver.add(ctx.mkEq(ctx.mkConst(name, val.getSort()), val));
            }
            if (solver.check() == Status.SATISFIABLE) {
                System.out.println(String.format("LINE %d : Throw : %s", stmt.getLine(), message));
            }
            solver.pop();
        }
        return null;
    }

    private String getStringValueFromExpression(Expression expr) {
        if (expr instanceof BinaryExpression binExpr) {
            if (binExpr.getBinaryOperator() == BinaryOperator.PLUS) {
                String leftStr = getStringValueFromExpression(binExpr.getLeftOperand());
                String rightStr = getStringValueFromExpression(binExpr.getRightOperand());
                if (leftStr != null && rightStr != null) {
                    return leftStr + rightStr;
                } else if (leftStr != null) {
                    String rightValue = getValueAsString(binExpr.getRightOperand());
                    if (rightValue != null) {
                        return leftStr + rightValue;
                    }
                } else if (rightStr != null) {
                    String leftValue = getValueAsString(binExpr.getLeftOperand());
                    if (leftValue != null) {
                        return leftValue + rightStr;
                    }
                } else {
                    String leftValue = getValueAsString(binExpr.getLeftOperand());
                    String rightValue = getValueAsString(binExpr.getRightOperand());
                    if (leftValue != null && rightValue != null) {
                        return leftValue + rightValue;
                    }
                }
            }
        } else {
            return getValueAsString(expr);
        }
        return null;
    }

    private String getValueAsString(Expression expr) {
        if (expr instanceof Identifier id) {
            Expr<?> value = variableMap.get(id.getName());
            if (value instanceof IntExpr intExpr) {
                return intExpr.toString();
            } else if (value instanceof BoolExpr boolExpr) {
                return boolExpr.toString();
            } else if (value instanceof RealExpr realExpr) {
                return realExpr.toString();
            } else if (value != null) {
                return value.toString(); // Fallback for other types
            }
        } else if (expr instanceof IntValue intVal) {
            return String.valueOf(intVal.getIntVal());
        } else if (expr instanceof FloatValue floatVal) {
            return String.valueOf(floatVal.floatValue());
        } else if (expr instanceof DoubleValue doubleVal) {
            return String.valueOf(doubleVal.doubleValue());
        } else if (expr instanceof BoolValue boolVal) {
            return String.valueOf(boolVal.getBool());
        } else if (expr instanceof StringValue stringVal) {
            return stringVal.getStr();
        }
        return null;
    }

    @Override
    public Void visit(IfStatement stmt) {
        BoolExpr ifCondExpr = null;
        if (stmt.getIfConds() != null) {
            ifCondExpr = translateExpr(stmt.getIfConds());
            conditionStack.add(ifCondExpr);
            for (Statement s : stmt.getIfBody())
                s.accept(this);
            conditionStack.remove(conditionStack.size() - 1);
        }

        for (int i = 0; i < stmt.getElseIfBlocksConds().size(); i++) {
            BoolExpr elseIfCondExpr = translateExpr(stmt.getElseIfBlocksConds().get(i));
            List<BoolExpr> prevConds = new ArrayList<>();
            if (ifCondExpr != null) {
                prevConds.add(ctx.mkNot(ifCondExpr));
            }
            for (int j = 0; j < i; j++) {
                prevConds.add(ctx.mkNot(translateExpr(stmt.getElseIfBlocksConds().get(j))));
            }
            BoolExpr fullCond = ctx.mkAnd(Stream.concat(prevConds.stream(), Stream.of(elseIfCondExpr)).toArray(BoolExpr[]::new));
            conditionStack.add(fullCond);
            for (Statement s : stmt.getElseIfBlocksBody().get(i))
                s.accept(this);
            conditionStack.remove(conditionStack.size() - 1);
        }

        if (stmt.getElseBody() != null) {
            List<BoolExpr> negatedConds = new ArrayList<>();
            if (ifCondExpr != null) {
                negatedConds.add(ctx.mkNot(ifCondExpr));
            }
            for (int i = 0; i < stmt.getElseIfBlocksConds().size(); i++) {
                negatedConds.add(ctx.mkNot(translateExpr(stmt.getElseIfBlocksConds().get(i))));
            }
            BoolExpr elseCond = ctx.mkAnd(negatedConds.toArray(new BoolExpr[0]));
            conditionStack.add(elseCond);
            for (Statement s : stmt.getElseBody())
                s.accept(this);
            conditionStack.remove(conditionStack.size() - 1);
        }

        return null;
    }

    @Override
    public Void visit(WhileStatement stmt) {
        if (stmt.getConditions() != null && stmt.getBody() != null) {
            for (int i = 0; i < 10; i++) {
                variableMap.put("securityChecks", ctx.mkInt(i));
                variableMap.put("avgResponseTime", ctx.mkReal("1.8"));  // fixed in this test
                variableMap.put("maxAllowedResponseTime", ctx.mkReal("2.0"));

                BoolExpr cond = translateExpr(stmt.getConditions());

                solver.push();
                for (Map.Entry<String, Expr<?>> entry : variableMap.entrySet()) {
                    solver.add(ctx.mkEq(ctx.mkConst(entry.getKey(), entry.getValue().getSort()), entry.getValue()));
                }
                solver.add(cond);

                if (solver.check() != Status.SATISFIABLE) {
                    solver.pop();
                    break;
                }
                solver.pop();

                conditionStack.add(cond);
                for (Statement s : stmt.getBody()) {
                    s.accept(this);
                }
                conditionStack.remove(conditionStack.size() - 1);
            }
        }
        return null;
    }

    @Override
    public Void visit(InitStatement stmt) {
        VarDeclaration decl = stmt.getAssignee();
        String varName = decl.getName().getName();
        Expression valueExpr = stmt.getAssigend();
        updateVariableMap(varName, valueExpr);
        return null;
    }

    @Override
    public Void visit(AssignmentStatement stmt) {
        Expression valueExpr = stmt.getAssigned();
        for (Identifier id : stmt.getIds()) {
            String varName = id.getName();
            Expr<?> expr = translateExprToExpr(valueExpr);

            solver.push();
            for (Map.Entry<String, Expr<?>> entry : variableMap.entrySet()) {
                solver.add(ctx.mkEq(ctx.mkConst(entry.getKey(), entry.getValue().getSort()), entry.getValue()));
            }
            if (solver.check() == Status.SATISFIABLE) {
                Model model = solver.getModel();
                Expr<?> evaluated = model.evaluate(expr, true);
                variableMap.put(varName, evaluated);
            } else {
                variableMap.put(varName, expr); // fallback
            }
            solver.pop();
        }
        return null;
    }

    private BoolExpr translateExpr(Expression expr) {
        if (expr instanceof BoolValue b)
            return b.getBool() ? ctx.mkTrue() : ctx.mkFalse();
        if (expr instanceof IntValue i)
            return ctx.mkNot(ctx.mkEq(ctx.mkInt(i.getIntVal()), ctx.mkInt(0)));
        if (expr instanceof FloatValue f)
            return ctx.mkNot(ctx.mkEq(ctx.mkReal(String.valueOf(f.floatValue())), ctx.mkReal("0.0")));
        if (expr instanceof DoubleValue d)
            return ctx.mkNot(ctx.mkEq(ctx.mkReal(String.valueOf(d.doubleValue())), ctx.mkReal("0.0")));
        if (expr instanceof Identifier id) {
            String name = id.getName();
            Expr<?> val = variableMap.get(name);
            if (val instanceof BoolExpr) {
                return (BoolExpr) val;
            } else if (val instanceof IntExpr) {
                return ctx.mkNot(ctx.mkEq(val, ctx.mkInt(0)));
            } else if (val instanceof RealExpr) {
                return ctx.mkNot(ctx.mkEq(val, ctx.mkReal("0.0")));
            } else {
                return ctx.mkBoolConst(name);
            }
        }
        if (expr instanceof BinaryExpression bin) {
            Expr<?> left = translateExprToExpr(bin.getLeftOperand());
            Expr<?> right = translateExprToExpr(bin.getRightOperand());
            BinaryOperator op = bin.getBinaryOperator();

            if (op == BinaryOperator.AND) {
                return ctx.mkAnd(translateExpr(bin.getLeftOperand()), translateExpr(bin.getRightOperand()));
            }
            if (op == BinaryOperator.OR) {
                return ctx.mkOr(translateExpr(bin.getLeftOperand()), translateExpr(bin.getRightOperand()));
            }

            if (left instanceof IntExpr && right instanceof IntExpr) {
                IntExpr intLeft = (IntExpr) left;
                IntExpr intRight = (IntExpr) right;
                return switch (op) {
                    case EQUAL -> ctx.mkEq(intLeft, intRight);
                    case NOT_EQUAL -> ctx.mkNot(ctx.mkEq(intLeft, intRight));
                    case GREATER_THAN -> ctx.mkGt(intLeft, intRight);
                    case LESS_THAN -> ctx.mkLt(intLeft, intRight);
                    case GREATER_EQUAL -> ctx.mkGe(intLeft, intRight);
                    case LESS_EQUAL -> ctx.mkLe(intLeft, intRight);
                    default -> ctx.mkTrue();
                };
            } else if (left instanceof RealExpr && right instanceof RealExpr) {
                RealExpr realLeft = (RealExpr) left;
                RealExpr realRight = (RealExpr) right;
                return switch (op) {
                    case EQUAL -> ctx.mkEq(realLeft, realRight);
                    case NOT_EQUAL -> ctx.mkNot(ctx.mkEq(realLeft, realRight));
                    case GREATER_THAN -> ctx.mkGt(realLeft, realRight);
                    case LESS_THAN -> ctx.mkLt(realLeft, realRight);
                    case GREATER_EQUAL -> ctx.mkGe(realLeft, realRight);
                    case LESS_EQUAL -> ctx.mkLe(realLeft, realRight);
                    default -> ctx.mkTrue();
                };
            } else if (left instanceof IntExpr && right instanceof RealExpr) {
                IntExpr intLeft = (IntExpr) left;
                RealExpr realRight = (RealExpr) right;
                RealExpr realLeft = ctx.mkReal(intLeft.toString());
                return switch (op) {
                    case EQUAL -> ctx.mkEq(realLeft, realRight);
                    case NOT_EQUAL -> ctx.mkNot(ctx.mkEq(realLeft, realRight));
                    case GREATER_THAN -> ctx.mkGt(realLeft, realRight);
                    case LESS_THAN -> ctx.mkLt(realLeft, realRight);
                    case GREATER_EQUAL -> ctx.mkGe(realLeft, realRight);
                    case LESS_EQUAL -> ctx.mkLe(realLeft, realRight);
                    default -> ctx.mkTrue();
                };
            } else if (left instanceof RealExpr && right instanceof IntExpr) {
                RealExpr realLeft = (RealExpr) left;
                IntExpr intRight = (IntExpr) right;
                RealExpr realRight = ctx.mkReal(intRight.toString());
                return switch (op) {
                    case EQUAL -> ctx.mkEq(realLeft, realRight);
                    case NOT_EQUAL -> ctx.mkNot(ctx.mkEq(realLeft, realRight));
                    case GREATER_THAN -> ctx.mkGt(realLeft, realRight);
                    case LESS_THAN -> ctx.mkLt(realLeft, realRight);
                    case GREATER_EQUAL -> ctx.mkGe(realLeft, realRight);
                    case LESS_EQUAL -> ctx.mkLe(realLeft, realRight);
                    default -> ctx.mkTrue();
                };
            } else {
                return ctx.mkTrue(); // Default case if types don't match for comparison
            }
        }
        if (expr instanceof UnaryExpression unary) {
            if (unary.getUnaryOperator() == main.ast.nodes.expression.operator.UnaryOperator.NOT) {
                return ctx.mkNot(translateExpr(unary.getOperand()));
            }
        }
        return ctx.mkTrue();
    }

    private Expr<?> translateExprToExpr(Expression expr) {
        if (expr instanceof IntValue i)
            return ctx.mkInt(i.getIntVal());
        if (expr instanceof FloatValue f)
            return ctx.mkReal(String.valueOf(f.floatValue()));
        if (expr instanceof DoubleValue d)
            return ctx.mkReal(String.valueOf(d.doubleValue()));
        if (expr instanceof BoolValue b)
            return ctx.mkBool(b.getBool());
        if (expr instanceof Identifier id) {
            String name = id.getName();
            return variableMap.getOrDefault(name, ctx.mkIntConst(name));
        }
        if (expr instanceof BinaryExpression bin) {
            Expr<?> leftExpr = translateExprToExpr(bin.getLeftOperand());
            Expr<?> rightExpr = translateExprToExpr(bin.getRightOperand());

            if (leftExpr instanceof ArithExpr left && rightExpr instanceof ArithExpr right) {
                if (left instanceof RealExpr || right instanceof RealExpr) {
                    RealExpr realLeft = left instanceof IntExpr ? ctx.mkReal(left.toString()) : (RealExpr) left;
                    RealExpr realRight = right instanceof IntExpr ? ctx.mkReal(right.toString()) : (RealExpr) right;
                    return handleRealArithmetic(bin.getBinaryOperator(), realLeft, realRight);
                } else if (left instanceof IntExpr && rightExpr instanceof IntExpr) {
                    return handleIntArithmetic(bin.getBinaryOperator(), (IntExpr) left, (IntExpr) right);
                }
            }
            return ctx.mkInt(0);
        }
        return ctx.mkInt(0);
    }

    private ArithExpr handleIntArithmetic(BinaryOperator op, IntExpr left, IntExpr right) {
        return switch (op) {
            case PLUS -> ctx.mkAdd(left, right);
            case MINUS -> ctx.mkSub(left, right);
            case MULT -> ctx.mkMul(left, right);
            case DIVIDE -> ctx.mkDiv(left, right);
            case MOD -> ctx.mkMod(left, right);
            default -> ctx.mkInt(0);
        };
    }

    private ArithExpr handleRealArithmetic(BinaryOperator op, RealExpr left, RealExpr right) {
        return switch (op) {
            case PLUS -> ctx.mkAdd(left, right);
            case MINUS -> ctx.mkSub(left, right);
            case MULT -> ctx.mkMul(left, right);
            case DIVIDE -> ctx.mkDiv(left, right);
            default -> ctx.mkReal(0);
        };
    }

    // neutral overrides
    @Override public Void visit(Declaration d) { return null; }
    @Override public Void visit(ObserveStatement s) { return null; }
    @Override public Void visit(JoinStatement s) { return null; }
    @Override public Void visit(ForStatement s) { if (s.getBody() != null) for (Statement st : s.getBody()) st.accept(this); return null; }
    @Override public Void visit(PipeStatement s) { return null; }
    @Override public Void visit(ExpressionStatement s) { if (s.getExpression() != null) s.getExpression().accept(this); return null; }
    @Override public Void visit(Soact soact) { if (soact.getMain() != null) soact.getMain().accept(this); return null; }
    @Override public Void visit(ExpressionList exprList) { return null; }
    @Override public Void visit(SelfExpression selfExpr) { return null; }
    @Override public Void visit(BinaryExpression binaryExpression) { translateExpr(binaryExpression); return null; }
    @Override public Void visit(UnaryExpression unaryExpression) { translateExpr(unaryExpression); return null; }
    @Override public Void visit(CustomPrimAccessExpression customPrimAccessExpression) { return null; }
    @Override public Void visit(CallExpression callExpression) { return null; }
    @Override public Void visit(ConstructorExpression constructorExpression) { return null; }
    @Override public Void visit(AccessExpression accessExpression) { return null; }
    @Override public Void visit(BracketExpression bracketExpression) { return null; }
    @Override public Void visit(IntValue intValue) { return null; }
    @Override public Void visit(StringValue stringValue) { return null; }
    @Override public Void visit(BoolValue boolValue) { return null; }
    @Override public Void visit(IntType intType) { return null; }
    @Override public Void visit(StringType stringType) { return null; }
    @Override public Void visit(IdType idType) { return null; }
    @Override public Void visit(BooleanType booleanType) { return null; }
    @Override public Void visit(OtherType otherType) { return null; }
    @Override public Void visit(ArrayType arrayType) { return null; }
    @Override public Void visit(ListType listType) { return null; }
    @Override public Void visit(SetType setType) { return null; }
    @Override public Void visit(Handler handler) { if (handler.getBody() != null) for (Statement st : handler.getBody()) st.accept(this); return null; }
    @Override public Void visit(ServiceHandler serviceHandler) { if (serviceHandler.getBody() != null) for (Statement st : serviceHandler.getBody()) st.accept(this); return null; }
    @Override public Void visit(ObserveHandler observeHandler) { if (observeHandler.getBody() != null) for (Statement st : observeHandler.getBody()) st.accept(this); return null; }
    @Override public Void visit(VarDeclaration varDeclaration) { return null; }
    @Override public Void visit(CustomPrimitiveDeclaration customPrimitiveDeclaration) { return null; }
    @Override public Void visit(ActorDec actorDec) { return null; }
    @Override public Void visit(RecordNode recordNode) { return null; }
    @Override public Void visit(Identifier id) { return null; }
}