package main.ast.nodes.expression.unary;

import main.ast.nodes.expression.ExpressionNode;
import main.visitor.ASTVisitor;

/**
 * Pre-decrement expression
 */
public class PreDecrementNode extends ExpressionNode {
    private ExpressionNode operand;

    public PreDecrementNode(ExpressionNode operand) {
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
