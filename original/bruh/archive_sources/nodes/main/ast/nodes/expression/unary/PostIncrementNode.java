package main.ast.nodes.expression.unary;

import main.ast.nodes.expression.ExpressionNode;
import main.visitor.ASTVisitor;

/**
 * Post-increment expression
 */
public class PostIncrementNode extends ExpressionNode {
    private ExpressionNode operand;

    public PostIncrementNode(ExpressionNode operand) {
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
