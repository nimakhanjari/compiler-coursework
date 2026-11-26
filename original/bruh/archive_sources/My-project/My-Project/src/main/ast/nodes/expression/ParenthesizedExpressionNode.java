package main.ast.nodes.expression;

import main.visitor.ASTVisitor;

/**
 * Parenthesized expression
 */
public class ParenthesizedExpressionNode extends ExpressionNode {
    private ExpressionNode expression;

    public ParenthesizedExpressionNode(ExpressionNode expression) {
        this.expression = expression;
    }

    public ExpressionNode getExpression() {
        return expression;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void print(int indent) {
        super.print(indent);
        expression.print(indent + 1);
    }
}
