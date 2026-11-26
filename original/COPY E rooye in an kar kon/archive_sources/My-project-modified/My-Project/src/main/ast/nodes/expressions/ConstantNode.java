package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public abstract class ConstantNode extends ExpressionNode {
    public ConstantNode(int line, int column) {
        super(line, column);
    }
}
