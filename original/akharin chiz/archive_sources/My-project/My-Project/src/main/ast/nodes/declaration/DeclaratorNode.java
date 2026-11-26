package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.ASTVisitor;

/**
 * Declarator node
 */
public class DeclaratorNode extends ASTNode {
    private PointerNode pointer;
    private DirectDeclaratorNode directDeclarator;

    public DeclaratorNode(PointerNode pointer, DirectDeclaratorNode directDeclarator) {
        this.pointer = pointer;
        this.directDeclarator = directDeclarator;
    }

    public PointerNode getPointer() {
        return pointer;
    }

    public DirectDeclaratorNode getDirectDeclarator() {
        return directDeclarator;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void print(int indent) {
        super.print(indent);
        if (pointer != null) {
            pointer.print(indent + 1);
        }
        directDeclarator.print(indent + 1);
    }
}
