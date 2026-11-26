package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public class LiteralExpression extends Expression {
    public enum Type {
        INT, FLOAT, CHAR, STRING, BOOL
    }

    private Object value;
    private Type type;

    public LiteralExpression(int line, int column, Object value, Type type) {
        super(line, column);
        this.value = value;
        this.type = type;
    }

    public Object getValue() {
        return value;
    }

    public Type getType() {
        return type;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
