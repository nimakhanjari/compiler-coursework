package ast.statement;

import ast.expression.Expression;
import visitor.ASTVisitor;

public class ReturnStatement extends Statement {
    private final Expression returnValue;

    public ReturnStatement(int line, int column, Expression returnValue) {
        super(line, column);
        this.returnValue = returnValue;
    }

    public Expression getReturnValue() {
        return returnValue;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

