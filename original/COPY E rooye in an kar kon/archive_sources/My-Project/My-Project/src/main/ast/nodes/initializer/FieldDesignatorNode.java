package main.ast.nodes.initializer;

import main.visitor.IVisitor;
import main.ast.nodes.expressions.IdentifierNode;

public class FieldDesignatorNode extends DesignatorNode {
    private IdentifierNode field;

    public FieldDesignatorNode(int line, int column, IdentifierNode field) {
        super(line, column);
        this.field = field;
    }

    public IdentifierNode getField() { return field; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
