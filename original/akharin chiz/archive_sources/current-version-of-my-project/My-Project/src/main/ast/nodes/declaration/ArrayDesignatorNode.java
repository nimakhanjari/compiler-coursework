package main.ast.nodes.declaration;

import main.ast.nodes.expression.ExpressionNode;
import main.visitor.ASTVisitor;

/**
 * Array designator [expr]
 */
public class ArrayDesignatorNode extends DesignatorNode {
    private ExpressionNode index;

    public ArrayDesignatorNode(ExpressionNode index) {
        this.index = index;
    }

    public ExpressionNode getIndex() {
        return index;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
