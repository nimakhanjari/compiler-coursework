package ast.statement;

import ast.expression.FunctionCallExpression;
import visitor.ASTVisitor;

public class FunctionCallStatement extends Statement {
    private final FunctionCallExpression functionCall;

    public FunctionCallStatement(int line, int column, FunctionCallExpression functionCall) {
        super(line, column);
        this.functionCall = functionCall;
    }

    public FunctionCallExpression getFunctionCall() {
        return functionCall;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

