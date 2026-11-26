package main.ast.nodes.expression.unary;

import main.ast.nodes.expression.ExpressionNode;
import main.ast.nodes.type.TypeNameNode;
import main.visitor.ASTVisitor;

/**
 * Sizeof type expression
 */
public class SizeofTypeNode extends ExpressionNode {
    private TypeNameNode typeName;

    public SizeofTypeNode(TypeNameNode typeName) {
        this.typeName = typeName;
    }

    public TypeNameNode getTypeName() {
        return typeName;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
