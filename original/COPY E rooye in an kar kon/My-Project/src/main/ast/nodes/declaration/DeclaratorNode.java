package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;

public class DeclaratorNode extends ASTNode {
    private PointerNode pointer; // Optional, can be null
    private DirectDeclaratorNode directDeclarator;

    public DeclaratorNode(int line, int column, PointerNode pointer, DirectDeclaratorNode directDeclarator) {
        super(line, column);
        this.pointer = pointer;
        this.directDeclarator = directDeclarator;
    }

    public PointerNode getPointer() { return pointer; }
    public DirectDeclaratorNode getDirectDeclarator() { return directDeclarator; }
    public boolean hasPointer() { return pointer != null; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

