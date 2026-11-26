package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public class PrimaryExpressionNode extends ExpressionNode {
    private String value;
    private Type type;

    public enum Type {
        IDENTIFIER, CONSTANT, STRING_LITERAL, PARENTHESIZED
    }

    public PrimaryExpressionNode(int line, int column, String value, Type type) {
        super(line, column);
        this.value = value;
        this.type = type;
    }

    public String getValue() { return value; }
    public Type getType() { return type; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
