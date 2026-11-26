package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public class IdentifierNode extends ExpressionNode {
    private String name;

    public IdentifierNode(int line, int column, String name) {
        super(line, column);
        this.name = name;
    }

    public String getName() { return name; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
