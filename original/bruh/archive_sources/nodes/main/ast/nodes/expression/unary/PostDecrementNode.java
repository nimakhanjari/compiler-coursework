package main.ast.nodes.expression.unary;

import main.ast.nodes.expression.ExpressionNode;
import main.visitor.ASTVisitor;

/**
 * Post-decrement expression
 */
public class PostDecrementNode extends ExpressionNode {
    private ExpressionNode operand;

    public PostDecrementNode(ExpressionNode operand) {
        this.operand = operand;
    }

    public ExpressionNode getOperand() {
        return operand;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
