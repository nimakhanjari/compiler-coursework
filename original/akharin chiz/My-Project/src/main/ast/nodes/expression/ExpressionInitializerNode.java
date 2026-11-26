package main.ast.nodes.expression;

import main.ast.nodes.declaration.InitializerNode;

public class ExpressionInitializerNode extends InitializerNode {
    private ExpressionNode expression;

    public ExpressionInitializerNode(ExpressionNode expression) {
        this.expression = expression;
    }

    // Getter
    public ExpressionNode getExpression() { return expression; }
}
