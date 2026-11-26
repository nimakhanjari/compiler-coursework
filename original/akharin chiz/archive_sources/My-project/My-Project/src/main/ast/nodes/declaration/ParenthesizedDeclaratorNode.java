package main.ast.nodes.declaration;

import main.visitor.ASTVisitor;

/**
 * Parenthesized declarator
 */
public class ParenthesizedDeclaratorNode extends DirectDeclaratorNode {
    private DeclaratorNode declarator;

    public ParenthesizedDeclaratorNode(DeclaratorNode declarator) {
        this.declarator = declarator;
    }

    public DeclaratorNode getDeclarator() {
        return declarator;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void print(int indent) {
        super.print(indent);
        declarator.print(indent + 1);
    }
}
