package main.ast.nodes.initializer;

import main.visitor.IVisitor;
import main.ast.nodes.expressions.ExpressionNode;

public class ExpressionInitializerNode extends InitializerNode {
    private ExpressionNode expression;

    public ExpressionInitializerNode(int line, int column, ExpressionNode expression) {
        super(line, column);
        this.expression = expression;
    }

    public ExpressionNode getExpression() { return expression; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
