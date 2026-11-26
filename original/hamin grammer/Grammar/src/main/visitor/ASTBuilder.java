package main.visitor;

import main.ast.nodes.*;
import main.ast.nodes.declaration.*;
import main.ast.nodes.expressions.*;
import main.ast.nodes.statements.*;
import main.ast.types.*;
import main.grammar.SimpleLangBaseVisitor;
import main.grammar.SimpleLangParser;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.ArrayList;
import java.util.List;

public class ASTBuilder extends SimpleLangBaseVisitor<ASTNode> {

    private int getLine(ParserRuleContext ctx) {
        return ctx.getStart().getLine();
    }

    private int getLine(Token token) {
        return token.getLine();
    }

    private int getColumn(ParserRuleContext ctx) {
        return ctx.getStart().getCharPositionInLine();
    }

    private int getColumn(Token token) {
        return token.getCharPositionInLine();
    }

    @Override
    public ASTNode visitProgram(SimpleLangParser.ProgramContext ctx) {
        Program program = new Program(getLine(ctx), getColumn(ctx));

        if (ctx.translationUnit() != null) {
            for (SimpleLangParser.ExternalDeclarationContext decl :
                    ctx.translationUnit().externalDeclaration()) {
                ASTNode node = visit(decl);
                if (node instanceof Statement) {
                    program.addStatement((Statement) node);
                }
                // Handle function declarations separately later
            }
        }

        return program;
    }

    @Override
    public ASTNode visitExternalDeclaration(SimpleLangParser.ExternalDeclarationContext ctx) {
        if (ctx.functionDefinition() != null) {
            return visit(ctx.functionDefinition());
        } else if (ctx.declaration() != null) {
            return visit(ctx.declaration());
        }
        // For stray semicolons, return null or a placeholder
        return null;
    }

    @Override
    public ASTNode visitFunctionDefinition(SimpleLangParser.FunctionDefinitionContext ctx) {
        // Extract return type
        Type returnType = null;
        if (ctx.declarationSpecifiers() != null) {
            returnType = extractTypeFromSpecifiers(ctx.declarationSpecifiers());
        } else {
            // Default to int if not specified
            returnType = new Type(getLine(ctx), getColumn(ctx), Type.TypeName.INT);
        }

        // Get identifier name from declarator
        String identifier = extractIdentifierFromDeclarator(ctx.declarator());

        FunctionDeclaration functionDecl = new FunctionDeclaration(
                getLine(ctx), getColumn(ctx), returnType, identifier);

        // Process parameters
        processParameters(ctx.declarator(), functionDecl);

        // Process function body
        if (ctx.compoundStatement() != null) {
            BlockStatement blockStatement = (BlockStatement) visit(ctx.compoundStatement());
            functionDecl.setBody(blockStatement);
        }

        return functionDecl;
    }

    private Type extractTypeFromSpecifiers(SimpleLangParser.DeclarationSpecifiersContext ctx) {
        // Default type if we can't determine
        Type type = new Type(getLine(ctx), getColumn(ctx), Type.TypeName.INT);
        boolean isConst = false;

        for (SimpleLangParser.DeclarationSpecifierContext spec : ctx.declarationSpecifier()) {
            if (spec.typeSpecifier() != null) {
                type = parseTypeSpecifier(spec.typeSpecifier());
            } else if (spec.Const() != null) {
                isConst = true;
            }
        }

        type.setConst(isConst);
        return type;
    }

    private Type parseTypeSpecifier(SimpleLangParser.TypeSpecifierContext ctx) {
        Type.TypeName typeName;
        int line = getLine(ctx);
        int column = getColumn(ctx);

        if (ctx.Void() != null) {
            typeName = Type.TypeName.VOID;
        } else if (ctx.Char() != null) {
            typeName = Type.TypeName.CHAR;
        } else if (ctx.Short() != null) {
            typeName = Type.TypeName.SHORT;
        } else if (ctx.Int() != null) {
            typeName = Type.TypeName.INT;
        } else if (ctx.Long() != null) {
            typeName = Type.TypeName.LONG;
        } else if (ctx.Float() != null) {
            typeName = Type.TypeName.FLOAT;
        } else if (ctx.Double() != null) {
            typeName = Type.TypeName.DOUBLE;
        } else if (ctx.Signed() != null) {
            typeName = Type.TypeName.SIGNED;
        } else if (ctx.Unsigned() != null) {
            typeName = Type.TypeName.UNSIGNED;
        } else if (ctx.Bool() != null) {
            typeName = Type.TypeName.BOOL;
        } else if (ctx.Identifier() != null) {
            return new Type(line, column, ctx.Identifier().getText());
        } else {
            // Default
            typeName = Type.TypeName.INT;
        }

        return new Type(line, column, typeName);
    }

    private String extractIdentifierFromDeclarator(SimpleLangParser.DeclaratorContext ctx) {
        if (ctx.directDeclarator().Identifier() != null) {
            return ctx.directDeclarator().Identifier().getText();
        } else if (ctx.directDeclarator().declarator() != null) {
            return extractIdentifierFromDeclarator(ctx.directDeclarator().declarator());
        }
        return ""; // Empty if can't find identifier
    }

    private void processParameters(SimpleLangParser.DeclaratorContext ctx,
                                   FunctionDeclaration functionDecl) {
        // Navigate to parameter list
        SimpleLangParser.DirectDeclaratorContext directDecl = ctx.directDeclarator();
        while (directDecl != null) {
            if (directDecl.parameterList() != null) {
                for (SimpleLangParser.ParameterDeclarationContext paramCtx :
                        directDecl.parameterList().parameterDeclaration()) {

                    // Extract parameter type
                    Type type = extractTypeFromSpecifiers(paramCtx.declarationSpecifiers());

                    // Extract parameter name, if available
                    String name = null;
                    if (paramCtx.declarator() != null) {
                        name = extractIdentifierFromDeclarator(paramCtx.declarator());
                    }

                    // Create and add parameter
                    Parameter param = new Parameter(getLine(paramCtx), getColumn(paramCtx), type, name);
                    functionDecl.addParameter(param);
                }
                break;
            } else if (directDecl.directDeclarator() != null) {
                directDecl = directDecl.directDeclarator();
            } else {
                break;
            }
        }
    }

    @Override
    public ASTNode visitDeclaration(SimpleLangParser.DeclarationContext ctx) {
        DeclarationStatement declStmt = new DeclarationStatement(getLine(ctx), getColumn(ctx));

        // Extract the type
        Type baseType = extractTypeFromSpecifiers(ctx.declarationSpecifiers());

        // Process initializers
        if (ctx.initDeclaratorList() != null) {
            for (SimpleLangParser.InitDeclaratorContext initCtx :
                    ctx.initDeclaratorList().initDeclarator()) {

                // Get variable name
                String identifier = extractIdentifierFromDeclarator(initCtx.declarator());

                // Process pointer and array modifiers to determine final type
                Type varType = processDeclaratorModifiers(baseType, initCtx.declarator());

                // Process initializer if present
                Expression initialValue = null;
                if (initCtx.initializer() != null) {
                    initialValue = (Expression) visit(initCtx.initializer());
                }

                // Create variable declaration
                VariableDeclaration varDecl = new VariableDeclaration(
                        getLine(initCtx), getColumn(initCtx), varType, identifier, initialValue);
                declStmt.addDeclaration(varDecl);
            }
        }

        return declStmt;
    }

    private Type processDeclaratorModifiers(Type baseType, SimpleLangParser.DeclaratorContext ctx) {
        // Handle pointers
        if (ctx.pointer() != null) {
            int pointerLevel = 0;
            for (TerminalNode star : ctx.pointer().Star()) {
                pointerLevel++;
            }
            baseType.setPointerLevel(pointerLevel);
        }

        // Handle arrays
        SimpleLangParser.DirectDeclaratorContext directCtx = ctx.directDeclarator();
        while (directCtx != null) {
            if (directCtx.LeftBracket() != null && directCtx.RightBracket() != null) {
                // This is an array declarator
                Expression sizeExpr = null;
                if (directCtx.expression() != null) {
                    sizeExpr = (Expression) visit(directCtx.expression());
                }

                baseType = new ArrayType(getLine(directCtx), getColumn(directCtx),
                        baseType, sizeExpr);
            }

            // Move to next level of direct declarator
            if (directCtx.directDeclarator() != null) {
                directCtx = directCtx.directDeclarator();
            } else {
                break;
            }
        }

        return baseType;
    }

    @Override
    public ASTNode visitInitializer(SimpleLangParser.InitializerContext ctx) {
        if (ctx.expression() != null) {
            return visit(ctx.expression());
        } else {
            // Handle array/struct initializers here
            // For now, return a placeholder
            return new LiteralExpression(getLine(ctx), getColumn(ctx),
                    0, LiteralExpression.Type.INT);
        }
    }

    @Override
    public ASTNode visitExpression(SimpleLangParser.ExpressionContext ctx) {
        // This is a complex rule with many alternatives
        if (ctx.Identifier() != null) {
            return new IdentifierExpression(getLine(ctx), getColumn(ctx), ctx.Identifier().getText());
        } else if (ctx.Constant() != null) {
            return parseLiteral(ctx.Constant());
        } else if (!ctx.StringLiteral().isEmpty()) {
            // Concatenate string literals
            StringBuilder sb = new StringBuilder();
            for (TerminalNode str : ctx.StringLiteral()) {
                String text = str.getText();
                // Remove quotes and handle escapes
                text = text.substring(1, text.length() - 1);
                sb.append(text);
            }
            return new LiteralExpression(getLine(ctx), getColumn(ctx),
                    sb.toString(), LiteralExpression.Type.STRING);
        } else if (ctx.LeftParen() != null && ctx.RightParen() != null &&
                ctx.LeftBrace() == null && ctx.typeName() == null) {
            // Parenthesized expression
            return visit(ctx.expression(0));
        } else if (ctx.LeftBracket() != null) {
            // Array access
            Expression array = (Expression) visit(ctx.expression(0));
            Expression index = (Expression) visit(ctx.expression(1));
            return new ArrayAccessExpression(getLine(ctx), getColumn(ctx), array, index);
        } else if (ctx.LeftParen() != null && ctx.RightParen() != null &&
                ctx.argumentExpressionList() != null) {
            // Function call
            Expression function = (Expression) visit(ctx.expression(0));
            FunctionCallExpression call = new FunctionCallExpression(
                    getLine(ctx), getColumn(ctx), function);

            if (ctx.argumentExpressionList() != null) {
                for (SimpleLangParser.ExpressionContext argCtx :
                        ctx.argumentExpressionList().expression()) {
                    Expression arg = (Expression) visit(argCtx);
                    call.addArgument(arg);
                }
            }

            return call;
        } else if (ctx.PlusPlus() != null && ctx.expression().size() == 1) {
            // Postfix increment/decrement
            Expression operand = (Expression) visit(ctx.expression(0));
            return new UnaryExpression(getLine(ctx), getColumn(ctx), operand,
                    UnaryExpression.UnaryOperator.POST_INC, false);
        } else if (ctx.MinusMinus() != null && ctx.expression().size() == 1) {
            // Postfix increment/decrement
            Expression operand = (Expression) visit(ctx.expression(0));
            return new UnaryExpression(getLine(ctx), getColumn(ctx), operand,
                    UnaryExpression.UnaryOperator.POST_DEC, false);
        } else if (ctx.unaryOperator() != null) {
            // Unary operator
            UnaryExpression.UnaryOperator op = parseUnaryOperator(ctx.unaryOperator());
            Expression operand = (Expression) visit(ctx.castExpression());
            return new UnaryExpression(getLine(ctx), getColumn(ctx), operand, op, true);
        } else if (ctx.Star() != null && ctx.expression().size() == 2) {
            // Binary operations
            Expression left = (Expression) visit(ctx.expression(0));
            Expression right = (Expression) visit(ctx.expression(1));
            BinaryExpression.BinaryOperator op = BinaryExpression.BinaryOperator.MUL;

            if (ctx.Div() != null) {
                op = BinaryExpression.BinaryOperator.DIV;
            } else if (ctx.Mod() != null) {
                op = BinaryExpression.BinaryOperator.MOD;
            }

            return new BinaryExpression(getLine(ctx), getColumn(ctx), left, right, op);
        } else if ((ctx.Plus() != null || ctx.Minus() != null) && ctx.expression().size() == 2) {
            // Additive
            Expression left = (Expression) visit(ctx.expression(0));
            Expression right = (Expression) visit(ctx.expression(1));
            BinaryExpression.BinaryOperator op = ctx.Plus() != null ?
                    BinaryExpression.BinaryOperator.ADD : BinaryExpression.BinaryOperator.SUB;

            return new BinaryExpression(getLine(ctx), getColumn(ctx), left, right, op);
        } else if ((ctx.LeftShift() != null || ctx.RightShift() != null) && ctx.expression().size() == 2) {
            // Shift
            Expression left = (Expression) visit(ctx.expression(0));
            Expression right = (Expression) visit(ctx.expression(1));
            BinaryExpression.BinaryOperator op = ctx.LeftShift() != null ?
                    BinaryExpression.BinaryOperator.LSHIFT : BinaryExpression.BinaryOperator.RSHIFT;

            return new BinaryExpression(getLine(ctx), getColumn(ctx), left, right, op);
        } else if ((ctx.Less() != null || ctx.Greater() != null ||
                ctx.LessEqual() != null || ctx.GreaterEqual() != null) &&
                ctx.expression().size() == 2) {
            // Relational
            Expression left = (Expression) visit(ctx.expression(0));
            Expression right = (Expression) visit(ctx.expression(1));
            BinaryExpression.BinaryOperator op;

            if (ctx.Less() != null) {
                op = BinaryExpression.BinaryOperator.LT;
            } else if (ctx.Greater() != null) {
                op = BinaryExpression.BinaryOperator.GT;
            } else if (ctx.LessEqual() != null) {
                op = BinaryExpression.BinaryOperator.LTE;
            } else {
                op = BinaryExpression.BinaryOperator.GTE;
            }

            return new BinaryExpression(getLine(ctx), getColumn(ctx), left, right, op);
        } else if ((ctx.Equal() != null || ctx.NotEqual() != null) && ctx.expression().size() == 2) {
            // Equality
            Expression left = (Expression) visit(ctx.expression(0));
            Expression right = (Expression) visit(ctx.expression(1));
            BinaryExpression.BinaryOperator op = ctx.Equal() != null ?
                    BinaryExpression.BinaryOperator.EQ : BinaryExpression.BinaryOperator.NEQ;

            return new BinaryExpression(getLine(ctx), getColumn(ctx), left, right, op);
        } else if (ctx.And() != null && ctx.expression().size() == 2) {
            // Bitwise AND
            Expression left = (Expression) visit(ctx.expression(0));
            Expression right = (Expression) visit(ctx.expression(1));
            return new BinaryExpression(getLine(ctx), getColumn(ctx), left, right,
                    BinaryExpression.BinaryOperator.BITAND);
        } else if (ctx.Xor() != null && ctx.expression().size() == 2) {
            // Bitwise XOR
            Expression left = (Expression) visit(ctx.expression(0));
            Expression right = (Expression) visit(ctx.expression(1));
            return new BinaryExpression(getLine(ctx), getColumn(ctx), left, right,
                    BinaryExpression.BinaryOperator.BITXOR);
        } else if (ctx.Or() != null && ctx.expression().size() == 2) {
            // Bitwise OR
            Expression left = (Expression) visit(ctx.expression(0));
            Expression right = (Expression) visit(ctx.expression(1));
            return new BinaryExpression(getLine(ctx), getColumn(ctx), left, right,
                    BinaryExpression.BinaryOperator.BITOR);
        } else if (ctx.AndAnd() != null && ctx.expression().size() == 2) {
            // Logical AND
            Expression left = (Expression) visit(ctx.expression(0));
            Expression right = (Expression) visit(ctx.expression(1));
            return new BinaryExpression(getLine(ctx), getColumn(ctx), left, right,
                    BinaryExpression.BinaryOperator.AND);
        } else if (ctx.OrOr() != null && ctx.expression().size() == 2) {
            // Logical OR
            Expression left = (Expression) visit(ctx.expression(0));
            Expression right = (Expression) visit(ctx.expression(1));
            return new BinaryExpression(getLine(ctx), getColumn(ctx), left, right,
                    BinaryExpression.BinaryOperator.OR);
        } else if (ctx.Question() != null && ctx.Colon() != null && ctx.expression().size() == 3) {
            // Ternary conditional
            Expression condition = (Expression) visit(ctx.expression(0));
            Expression thenExpr = (Expression) visit(ctx.expression(1));
            Expression elseExpr = (Expression) visit(ctx.expression(2));
            return new ConditionalExpression(getLine(ctx), getColumn(ctx),
                    condition, thenExpr, elseExpr);
        } else if (ctx.assignmentOperator() != null) {
            // Assignment
            Expression lhs = (Expression) visit(ctx.expression(0));
            Expression rhs = (Expression) visit(ctx.expression(1));
            AssignmentExpression.AssignmentOperator op = parseAssignmentOperator(ctx.assignmentOperator());

            return new AssignmentExpression(getLine(ctx), getColumn(ctx), lhs, rhs, op);
        }

        // Default fallback
        return new LiteralExpression(getLine(ctx), getColumn(ctx), 0, LiteralExpression.Type.INT);
    }

    private LiteralExpression parseLiteral(TerminalNode constantNode) {
        String text = constantNode.getText();
        int line = getLine(constantNode.getSymbol());
        int column = getColumn(constantNode.getSymbol());

        // Check if it's an integer, float, character, etc.
        if (text.startsWith("'") && text.endsWith("'")) {
            // Character literal
            char value = text.charAt(1); // Simplistic - doesn't handle escapes
            return new LiteralExpression(line, column, value, LiteralExpression.Type.CHAR);
        } else if (text.contains(".") || text.contains("e") || text.contains("E")) {
            // Float literal
            try {
                float value = Float.parseFloat(text);
                return new LiteralExpression(line, column, value, LiteralExpression.Type.FLOAT);
            } catch (NumberFormatException e) {
                return new LiteralExpression(line, column, 0.0f, LiteralExpression.Type.FLOAT);
            }
        } else {
            // Integer literal
            try {
                int value = Integer.parseInt(text);
                return new LiteralExpression(line, column, value, LiteralExpression.Type.INT);
            } catch (NumberFormatException e) {
                return new LiteralExpression(line, column, 0, LiteralExpression.Type.INT);
            }
        }
    }

    private UnaryExpression.UnaryOperator parseUnaryOperator(SimpleLangParser.UnaryOperatorContext ctx) {
        if (ctx.Plus() != null) {
            return UnaryExpression.UnaryOperator.PLUS;
        } else if (ctx.Minus() != null) {
            return UnaryExpression.UnaryOperator.MINUS;
        } else if (ctx.Not() != null) {
            return UnaryExpression.UnaryOperator.NOT;
        } else if (ctx.Tilde() != null) {
            return UnaryExpression.UnaryOperator.BIT_NOT;
        } else if (ctx.And() != null) {
            return UnaryExpression.UnaryOperator.PLUS; // Address-of operator not defined yet
        } else if (ctx.Star() != null) {
            return UnaryExpression.UnaryOperator.PLUS; // Dereference operator not defined yet
        }

        // Default
        return UnaryExpression.UnaryOperator.PLUS;
    }

    private AssignmentExpression.AssignmentOperator parseAssignmentOperator(
            SimpleLangParser.AssignmentOperatorContext ctx) {
        if (ctx.Assign() != null) {
            return AssignmentExpression.AssignmentOperator.ASSIGN;
        } else if (ctx.StarAssign() != null) {
            return AssignmentExpression.AssignmentOperator.MUL_ASSIGN;
        } else if (ctx.DivAssign() != null) {
            return AssignmentExpression.AssignmentOperator.DIV_ASSIGN;
        } else if (ctx.ModAssign() != null) {
            return AssignmentExpression.AssignmentOperator.MOD_ASSIGN;
        } else if (ctx.PlusAssign() != null) {
            return AssignmentExpression.AssignmentOperator.ADD_ASSIGN;
        } else if (ctx.MinusAssign() != null) {
            return AssignmentExpression.AssignmentOperator.SUB_ASSIGN;
        } else if (ctx.LeftShiftAssign() != null) {
            return AssignmentExpression.AssignmentOperator.LSHIFT_ASSIGN;
        } else if (ctx.RightShiftAssign() != null) {
            return AssignmentExpression.AssignmentOperator.RSHIFT_ASSIGN;
        } else if (ctx.AndAssign() != null) {
            return AssignmentExpression.AssignmentOperator.BIT_AND_ASSIGN;
        } else if (ctx.XorAssign() != null) {
            return AssignmentExpression.AssignmentOperator.BIT_XOR_ASSIGN;
        } else if (ctx.OrAssign() != null) {
            return AssignmentExpression.AssignmentOperator.BIT_OR_ASSIGN;
        }

        // Default
        return AssignmentExpression.AssignmentOperator.ASSIGN;
    }

    @Override
    public ASTNode visitCompoundStatement(SimpleLangParser.CompoundStatementContext ctx) {
        BlockStatement block = new BlockStatement(getLine(ctx), getColumn(ctx));

        if (ctx.blockItem() != null && !ctx.blockItem().isEmpty()) {
            for (SimpleLangParser.BlockItemContext itemCtx : ctx.blockItem()) {
                ASTNode node = visit(itemCtx);
                if (node instanceof Statement) {
                    block.addStatement((Statement) node);
                }
            }
        }

        return block;
    }

    @Override
    public ASTNode visitBlockItem(SimpleLangParser.BlockItemContext ctx) {
        if (ctx.statement() != null) {
            return visit(ctx.statement());
        } else if (ctx.declaration() != null) {
            return visit(ctx.declaration());
        }
        return null;
    }

    @Override
    public ASTNode visitStatement(SimpleLangParser.StatementContext ctx) {
        if (ctx.compoundStatement() != null) {
            return visit(ctx.compoundStatement());
        } else if (ctx.expressionStatement() != null) {
            return visit(ctx.expressionStatement());
        } else if (ctx.selectionStatement() != null) {
            return visit(ctx.selectionStatement());
        } else if (ctx.iterationStatement() != null) {
            return visit(ctx.iterationStatement());
        } else if (ctx.jumpStatement() != null) {
            return visit(ctx.jumpStatement());
        }
        return null;
    }

    @Override
    public ASTNode visitExpressionStatement(SimpleLangParser.ExpressionStatementContext ctx) {
        if (ctx.expression() != null) {
            Expression expr = (Expression) visit(ctx.expression());
            return new ExpressionStatement(getLine(ctx), getColumn(ctx), expr);
        }
        // Empty statement - just a semicolon
        return new ExpressionStatement(getLine(ctx), getColumn(ctx), null);
    }

    @Override
    public ASTNode visitSelectionStatement(SimpleLangParser.SelectionStatementContext ctx) {
        Expression condition = (Expression) visit(ctx.expression());
        Statement thenBody = (Statement) visit(ctx.statement(0));
        Statement elseBody = null;
        if (ctx.statement().size() > 1) {
            elseBody = (Statement) visit(ctx.statement(1));
        }

        return new IfStatement(getLine(ctx), getColumn(ctx), condition, thenBody, elseBody);
    }

    @Override
    public ASTNode visitIterationStatement(SimpleLangParser.IterationStatementContext ctx) {
        if (ctx.While() != null && ctx.Do() == null) {
            // While loop
            Expression condition = (Expression) visit(ctx.expression());
            Statement body = (Statement) visit(ctx.statement());
            return new WhileStatement(getLine(ctx), getColumn(ctx), condition, body);
        } else if (ctx.Do() != null && ctx.While() != null) {
            // Do-while loop
            Expression condition = (Expression) visit(ctx.expression());
            Statement body = (Statement) visit(ctx.statement());
            return new DoWhileStatement(getLine(ctx), getColumn(ctx), body, condition);
        } else if (ctx.For() != null) {
            // For loop
            Statement initialization = null;
            Expression condition = null;
            Statement body = (Statement) visit(ctx.statement());

            SimpleLangParser.ForConditionContext forCond = ctx.forCondition();

            // Parse initialization
            if (forCond.forDeclaration() != null) {
                // Declaration form
                Type type = extractTypeFromSpecifiers(forCond.forDeclaration().declarationSpecifiers());
                DeclarationStatement declStmt = new DeclarationStatement(getLine(forCond), getColumn(forCond));

                if (forCond.forDeclaration().initDeclaratorList() != null) {
                    for (SimpleLangParser.InitDeclaratorContext initDeclCtx :
                            forCond.forDeclaration().initDeclaratorList().initDeclarator()) {

                        String name = extractIdentifierFromDeclarator(initDeclCtx.declarator());
                        Type varType = processDeclaratorModifiers(type, initDeclCtx.declarator());

                        Expression initExpr = null;
                        if (initDeclCtx.initializer() != null) {
                            initExpr = (Expression) visit(initDeclCtx.initializer());
                        }

                        VariableDeclaration varDecl = new VariableDeclaration(
                                getLine(initDeclCtx), getColumn(initDeclCtx),
                                varType, name, initExpr);

                        declStmt.addDeclaration(varDecl);
                    }
                }

                initialization = declStmt;
            } else if (forCond.expression() != null) {
                // Expression form
                Expression expr = null;
                if (forCond.forExpression(0) != null) {
                    expr = (Expression) visit(forCond.forExpression(0));
                }
                initialization = new ExpressionStatement(getLine(forCond), getColumn(forCond), expr);

            }

            // Parse condition
            if (forCond.forExpression() != null && forCond.forExpression().size() > 0 &&
                    forCond.forExpression(0).expression() != null &&
                    !forCond.forExpression(0).expression().isEmpty()) {

                condition = (Expression) visit(forCond.forExpression(0).expression(0));
            }

            // Create for statement
            ForStatement forStmt = new ForStatement(getLine(ctx), getColumn(ctx),
                    initialization, condition, body);

            // Parse update expressions
            if (forCond.forExpression() != null && forCond.forExpression().size() > 1) {
                for (SimpleLangParser.ExpressionContext exprCtx :
                        forCond.forExpression(1).expression()) {
                    forStmt.addUpdate((Expression) visit(exprCtx));
                }
            }

            return forStmt;
        }

        return null;
    }

    @Override
    public ASTNode visitJumpStatement(SimpleLangParser.JumpStatementContext ctx) {
        if (ctx.Continue() != null) {
            return new JumpStatement(getLine(ctx), getColumn(ctx), JumpStatement.JumpType.CONTINUE);
        } else if (ctx.Break() != null) {
            return new JumpStatement(getLine(ctx), getColumn(ctx), JumpStatement.JumpType.BREAK);
        } else if (ctx.Return() != null) {
            Expression expr = null;
            if (ctx.expression() != null) {
                expr = (Expression) visit(ctx.expression());
            }
            return new ReturnStatement(getLine(ctx), getColumn(ctx), expr);
        }
        return null;
    }

    // Add more visitor methods as needed
}
