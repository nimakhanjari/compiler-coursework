package main.ast.nodes.declaration;

import main.ast.nodes.expression.ExpressionNode;
import main.ast.nodes.type.TypeNode;
import main.visitor.ASTVisitor;
import java.util.List;

/**
 * Array declarator
 */
public class ArrayDeclaratorNode extends DirectDeclaratorNode {
    private DirectDeclaratorNode declarator;
    private List<TypeNode> typeQualifiers;
    private ExpressionNode sizeExpression;
    private boolean isStatic;
    private boolean isVLA; // Variable Length Array

    public ArrayDeclaratorNode(DirectDeclaratorNode declarator,
                               List<TypeNode> typeQualifiers,
                               ExpressionNode sizeExpression,
                               boolean isStatic,
                               boolean isVLA) {
        this.declarator = declarator;
        this.typeQualifiers = typeQualifiers;
        this.sizeExpression = sizeExpression;
        this.isStatic = isStatic;
        this.isVLA = isVLA;
    }

    public DirectDeclaratorNode getDeclarator() {
        return declarator;
    }

    public List<TypeNode> getTypeQualifiers() {
        return typeQualifiers;
    }

    public ExpressionNode getSizeExpression() {
        return sizeExpression;
    }

    public boolean isStatic() {
        return isStatic;
    }

    public boolean isVLA() {
        return isVLA;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void print(int indent) {
        super.print(indent);
        declarator.print(indent + 1);
        if (sizeExpression != null) {
            sizeExpression.print(indent + 1);
        }
    }
}
