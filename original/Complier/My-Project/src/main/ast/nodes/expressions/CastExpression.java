package main.ast.nodes.expressions;

import main.ast.nodes.declaration.Type;
import main.visitor.IVisitor;

public class CastExpression extends Expression {
    private Type targetType;
    private Expression expression;

    public CastExpression(int line, int column, Type targetType, Expression expression) {
        super(line, column);
        this.targetType = targetType;
        this.expression = expression;
    }

    public Type getTargetType() {
        return targetType;
    }

    public Expression getExpression() {
        return expression;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
