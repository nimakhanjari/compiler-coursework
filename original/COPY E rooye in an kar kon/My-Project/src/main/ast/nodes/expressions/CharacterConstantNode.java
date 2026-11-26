package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public class CharacterConstantNode extends ConstantNode {
    private String value; // Store as string to preserve format

    public CharacterConstantNode(int line, int column, String value) {
        super(line, column);
        this.value = value;
    }

    public String getValue() { return value; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

