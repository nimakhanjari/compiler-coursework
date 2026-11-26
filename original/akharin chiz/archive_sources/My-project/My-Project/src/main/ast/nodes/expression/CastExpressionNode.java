package main.ast.nodes.expression;

import main.ast.nodes.type.TypeNameNode;

public class CastExpressionNode extends ExpressionNode {
    private TypeNameNode typeName;
    private ExpressionNode expression;

    public CastExpressionNode(TypeNameNode typeName, ExpressionNode expression) {
        this.typeName = typeName;
        this.expression = expression;
    }

    // Getters
    public TypeNameNode getTypeName() { return typeName; }
    public ExpressionNode getExpression() { return expression; }
}
