package main.ast.nodes.expression.unary;

import main.ast.nodes.expression.ExpressionNode;
import main.visitor.ASTVisitor;

/**
 * Sizeof expression
 */
public class SizeofExpressionNode extends ExpressionNode {
    private ExpressionNode expression;

    public SizeofExpressionNode(ExpressionNode expression) {
        this.expression = expression;
    }

    public ExpressionNode getExpression() {
        return expression;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
