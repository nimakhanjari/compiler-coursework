package main.ast.nodes.expressions;

import main.visitor.IVisitor;
import main.ast.nodes.type.TypeNameNode;

public class CastExpressionNode extends ExpressionNode {
    private TypeNameNode typeName;
    private ExpressionNode expression;

    public CastExpressionNode(int line, int column, TypeNameNode typeName, ExpressionNode expression) {
        super(line, column);
        this.typeName = typeName;
        this.expression = expression;
    }

    public TypeNameNode getTypeName() { return typeName; }
    public ExpressionNode getExpression() { return expression; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

