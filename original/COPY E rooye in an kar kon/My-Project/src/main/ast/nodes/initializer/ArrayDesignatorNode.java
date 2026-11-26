package main.ast.nodes.initializer;

import main.visitor.IVisitor;
import main.ast.nodes.expressions.ExpressionNode;

public class ArrayDesignatorNode extends DesignatorNode {
    private ExpressionNode index;

    public ArrayDesignatorNode(int line, int column, ExpressionNode index) {
        super(line, column);
        this.index = index;
    }

    public ExpressionNode getIndex() { return index; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
