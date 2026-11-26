package main.ast.nodes.type;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import main.ast.nodes.declaration.PointerNode;

public class AbstractDeclaratorNode extends ASTNode {
    private PointerNode pointer; // Optional, can be null
    private DirectAbstractDeclaratorNode directAbstractDeclarator; // Optional, can be null

    public AbstractDeclaratorNode(int line, int column,
                                  PointerNode pointer,
                                  DirectAbstractDeclaratorNode directAbstractDeclarator) {
        super(line, column);
        this.pointer = pointer;
        this.directAbstractDeclarator = directAbstractDeclarator;
    }

    public PointerNode getPointer() { return pointer; }
    public DirectAbstractDeclaratorNode getDirectAbstractDeclarator() { return directAbstractDeclarator; }
    public boolean hasPointer() { return pointer != null; }
    public boolean hasDirectAbstractDeclarator() { return directAbstractDeclarator != null; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
