package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.ASTVisitor;

/**
 * Abstract declarator
 */
public class AbstractDeclaratorNode extends ASTNode {
    private PointerNode pointer;
    private DirectAbstractDeclaratorNode directAbstractDeclarator;

    public AbstractDeclaratorNode(PointerNode pointer,
                                  DirectAbstractDeclaratorNode directAbstractDeclarator) {
        this.pointer = pointer;
        this.directAbstractDeclarator = directAbstractDeclarator;
    }

    public PointerNode getPointer() {
        return pointer;
    }

    public DirectAbstractDeclaratorNode getDirectAbstractDeclarator() {
        return directAbstractDeclarator;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
