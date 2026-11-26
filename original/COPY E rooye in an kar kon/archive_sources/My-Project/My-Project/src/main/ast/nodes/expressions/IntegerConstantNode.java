package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public class IntegerConstantNode extends ConstantNode {
    private String value; // Store as string to preserve format (hex, octal, etc.)

    public IntegerConstantNode(int line, int column, String value) {
        super(line, column);
        this.value = value;
    }

    public String getValue() { return value; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
