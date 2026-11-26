package main.ast.nodes.statements;

import main.ast.nodes.expressions.Expression;
import main.visitor.IVisitor;

public class ExpressionStatement extends Statement {
    private Expression expression;

    public ExpressionStatement(int line, int column, Expression expression) {
        super(line, column);
        this.expression = expression;
    }

    public Expression getExpression() {
        return expression;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
