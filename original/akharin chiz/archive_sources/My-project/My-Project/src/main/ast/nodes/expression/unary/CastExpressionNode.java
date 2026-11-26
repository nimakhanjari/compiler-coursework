package main.ast.nodes.expression.unary;

import main.ast.nodes.expression.ExpressionNode;
import main.ast.nodes.type.TypeNameNode;
import main.visitor.ASTVisitor;

/**
 * Cast expression
 */
public class CastExpressionNode extends ExpressionNode {
    private TypeNameNode typeName;
    private ExpressionNode expression;

    public CastExpressionNode(TypeNameNode typeName, ExpressionNode expression) {
        this.typeName = typeName;
        this.expression = expression;
    }

    public TypeNameNode getTypeName() {
        return typeName;
    }

    public ExpressionNode getExpression() {
        return expression;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
