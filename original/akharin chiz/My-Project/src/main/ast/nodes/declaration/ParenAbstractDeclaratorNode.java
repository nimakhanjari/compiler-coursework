package main.ast.nodes.declaration;

import main.visitor.ASTVisitor;

/**
 * Parenthesized abstract declarator
 */
public class ParenAbstractDeclaratorNode extends DirectAbstractDeclaratorNode {
    private AbstractDeclaratorNode abstractDeclarator;

    public ParenAbstractDeclaratorNode(AbstractDeclaratorNode abstractDeclarator) {
        this.abstractDeclarator = abstractDeclarator;
    }

    public AbstractDeclaratorNode getAbstractDeclarator() {
        return abstractDeclarator;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
