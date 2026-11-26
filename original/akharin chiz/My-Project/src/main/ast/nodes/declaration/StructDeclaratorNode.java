package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.ast.nodes.expression.ExpressionNode;

public class StructDeclaratorNode extends ASTNode {
    private DeclaratorNode declarator;
    private ExpressionNode bitField;

    public StructDeclaratorNode(DeclaratorNode declarator, ExpressionNode bitField) {
        this.declarator = declarator;
        this.bitField = bitField;
    }

    // Getters
    public DeclaratorNode getDeclarator() { return declarator; }
    public ExpressionNode getBitField() { return bitField; }
}
