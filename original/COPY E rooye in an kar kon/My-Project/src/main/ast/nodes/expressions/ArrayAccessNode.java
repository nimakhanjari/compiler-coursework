package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public class ArrayAccessNode extends ExpressionNode {
    private ExpressionNode array;
    private ExpressionNode index;

    public ArrayAccessNode(int line, int column, ExpressionNode array, ExpressionNode index) {
        super(line, column);
        this.array = array;
        this.index = index;
    }

    public ExpressionNode getArray() { return array; }
    public ExpressionNode getIndex() { return index; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
