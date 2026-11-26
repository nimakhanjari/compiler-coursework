package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public class PostfixIncrementNode extends ExpressionNode {
    private ExpressionNode expression;

    public PostfixIncrementNode(int line, int column, ExpressionNode expression) {
        super(line, column);
        this.expression = expression;
    }

    public ExpressionNode getExpression() { return expression; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
