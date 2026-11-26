package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.ast.nodes.type.TypeNode;
import main.visitor.ASTVisitor;
import java.util.List;

/**
 * Pointer node
 */
public class PointerNode extends ASTNode {
    private List<TypeNode> typeQualifiers;
    private PointerNode pointer;

    public PointerNode(List<TypeNode> typeQualifiers, PointerNode pointer) {
        this.typeQualifiers = typeQualifiers;
        this.pointer = pointer;
    }

    public List<TypeNode> getTypeQualifiers() {
        return typeQualifiers;
    }

    public PointerNode getPointer() {
        return pointer;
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
    }
}
