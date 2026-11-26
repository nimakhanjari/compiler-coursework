package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;

public class DeclaratorNode extends ASTNode {
    private PointerNode pointer;
    private DirectDeclaratorNode directDeclarator;

    public DeclaratorNode(int line, int column, PointerNode pointer, DirectDeclaratorNode directDeclarator) {
        super(line, column);
        this.pointer = pointer;
        this.directDeclarator = directDeclarator;
    }

    public PointerNode getPointer() { return pointer; }
    public void setPointer(PointerNode pointer) { this.pointer = pointer; }

    public DirectDeclaratorNode getDirectDeclarator() { return directDeclarator; }
    public void setDirectDeclarator(DirectDeclaratorNode directDeclarator) {
        this.directDeclarator = directDeclarator;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
