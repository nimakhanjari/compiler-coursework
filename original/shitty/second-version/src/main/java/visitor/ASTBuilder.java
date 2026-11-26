package visitor;

import ast.ASTNode;
import ast.declaration.*;
import ast.expression.*;
import ast.statement.*;
import ast.type.*;
import main.grammar.SimpleLangBaseVisitor;
import main.grammar.SimpleLangParser;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.Token;

public class ASTBuilder extends SimpleLangBaseVisitor<ASTNode> {

    private int getLine(ParserRuleContext ctx) {
        return ctx.getStart().getLine();
    }

    private int getColumn(ParserRuleContext ctx) {
        return ctx.getStart().getCharPositionInLine();
    }

    private int getLine(Token token) {
        return token.getLine();
    }

    private int getColumn(Token token) {
        return token.getCharPositionInLine();
    }

    @Override
    public ASTNode visitProgram(SimpleLangParser.ProgramContext ctx) {
        Program program = new Program(getLine(ctx), getColumn(ctx));

        for (SimpleLangParser.Func_decContext funcContext : ctx.func_dec()) {
            program.addFunction((FunctionDeclaration) visit(funcContext));
        }

        program.setMainFunction((MainFunction) visit(ctx.main()));

        return program;
    }

    @Override
    public ASTNode visitFunc_dec(SimpleLangParser.Func_decContext ctx) {
        FunctionDeclaration func = new FunctionDeclaration(
                getLine(ctx),
                getColumn(ctx),
                ctx.ID().getText()
        );

        // Add statements to the function body
        for (SimpleLangParser.StmtContext stmtContext : ctx.stmt()) {
            func.addStatement((Statement) visit(stmtContext));
        }

        return func;
    }

    @Override
    public ASTNode visitMain(SimpleLangParser.MainContext ctx) {
        MainFunction main = new MainFunction(getLine(ctx), getColumn(ctx));

        // Add statements to the main function body
        for (SimpleLangParser.StmtContext stmtContext : ctx.stmt()) {
            main.addStatement((Statement) visit(stmtContext));
        }

        return main;
    }

    @Override
    public ASTNode visitAssign(SimpleLangParser.AssignContext ctx) {
        return new AssignmentStatement(
                getLine(ctx),
                getColumn(ctx),
                ctx.ID().getText(),
                (Expression) visit(ctx.expr())
        );
    }

    @Override
    public ASTNode visitIf_stmt(SimpleLangParser.If_stmtContext ctx) {
        Expression condition = (Expression) visit(ctx.expr());
        Statement thenStmt = (Statement) visit(ctx.stmt(0));

        Statement elseStmt = null;
        if (ctx.ELSE() != null) {
            elseStmt = (Statement) visit(ctx.stmt(1));
        }

        return new IfStatement(
                getLine(ctx),
                getColumn(ctx),
                condition,
                thenStmt,
                elseStmt
        );
    }

    @Override
    public ASTNode visitVar_dec(SimpleLangParser.Var_decContext ctx) {
        PrimitiveType.TypeKind typeKind = PrimitiveType.TypeKind.fromString(ctx.TYPE().getText());
        PrimitiveType type = new PrimitiveType(getLine(ctx.TYPE().getSymbol()), getColumn(ctx.TYPE().getSymbol()), typeKind);

        return new VarDeclaration(
                getLine(ctx),
                getColumn(ctx),
                type,
                ctx.ID().getText()
        );
    }

    @Override
    public ASTNode visitFunc_call(SimpleLangParser.Func_callContext ctx) {
        return new FunctionCallExpression(
                getLine(ctx),
                getColumn(ctx),
                ctx.ID().getText()
        );
    }

    @Override
    public ASTNode visitStmt(SimpleLangParser.StmtContext ctx) {
        if (ctx.assign() != null) {
            return visit(ctx.assign());
        } else if (ctx.if_stmt() != null) {
            return visit(ctx.if_stmt());
        } else if (ctx.var_dec() != null) {
            return visit(ctx.var_dec());
        } else if (ctx.func_call() != null) {
            FunctionCallExpression funcCall = (FunctionCallExpression) visit(ctx.func_call());
            return new FunctionCallStatement(getLine(ctx), getColumn(ctx), funcCall);
        } else if (ctx.return_stmt() != null) {
            return visit(ctx.return_stmt());
        }
        return null;
    }

    @Override
    public ASTNode visitReturn_stmt(SimpleLangParser.Return_stmtContext ctx) {
        return new ReturnStatement(
                getLine(ctx),
                getColumn(ctx),
                (Expression) visit(ctx.expr())
        );
    }

    @Override
    public ASTNode visitExpr(SimpleLangParser.ExprContext ctx) {
        if (ctx.primary_expr() != null) {
            return visit(ctx.primary_expr());
        } else if (ctx.func_call() != null) {
            return visit(ctx.func_call());
        } else if (ctx.op != null) {
            // Binary expression
            String opText = ctx.op.getText();
            BinaryExpression.Operator op = BinaryExpression.Operator.fromString(opText);

            return new BinaryExpression(
                    getLine(ctx),
                    getColumn(ctx),
                    (Expression) visit(ctx.expr(0)),
                    op,
                    (Expression) visit(ctx.expr(1))
            );
        } else if (ctx.getChildCount() > 1 && (ctx.getChild(1).getText().equals("++") || ctx.getChild(1).getText().equals("--"))) {
            // Unary postfix expression
            String opText = ctx.getChild(1).getText();
            UnaryExpression.Operator op = UnaryExpression.Operator.fromString(opText);

            return new UnaryExpression(
                    getLine(ctx),
                    getColumn(ctx),
                    (Expression) visit(ctx.expr(0)),
                    op
            );
        }

        return null; // Should not reach here
    }

    @Override
    public ASTNode visitPrimary_expr(SimpleLangParser.Primary_exprContext ctx) {
        if (ctx.ID() != null) {
            return new IdentifierExpression(
                    getLine(ctx),
                    getColumn(ctx),
                    ctx.ID().getText()
            );
        } else if (ctx.INT_VAL() != null) {
            return new IntLiteral(
                    getLine(ctx),
                    getColumn(ctx),
                    Integer.parseInt(ctx.INT_VAL().getText())
            );
        } else if (ctx.BOOL_VAL() != null) {
            return new BoolLiteral(
                    getLine(ctx),
                    getColumn(ctx),
                    Boolean.parseBoolean(ctx.BOOL_VAL().getText())
            );
        } else if (ctx.STR_VAL() != null) {
            // Remove the quotes from the string literal
            String text = ctx.STR_VAL().getText();
            text = text.substring(1, text.length() - 1);

            return new StringLiteral(
                    getLine(ctx),
                    getColumn(ctx),
                    text
            );
        } else if (ctx.DOUBLE_VAL() != null) {
            return new DoubleLiteral(
                    getLine(ctx),
                    getColumn(ctx),
                    Double.parseDouble(ctx.DOUBLE_VAL().getText())
            );
        }

        return null; // Should not reach here
    }
}
