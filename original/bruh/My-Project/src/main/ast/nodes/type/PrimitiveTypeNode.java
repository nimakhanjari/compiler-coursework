package main.ast.nodes.type;

import main.visitor.ASTVisitor;

/**
 * Primitive type node
 */
public class PrimitiveTypeNode extends TypeNode {
    public enum PrimitiveType {
        VOID, CHAR, SHORT, INT, LONG, FLOAT, DOUBLE,
        SIGNED, UNSIGNED, BOOL, COMPLEX, IMAGINARY
    }

    private PrimitiveType type;

    public PrimitiveTypeNode(PrimitiveType type) {
        this.type = type;
    }

    public PrimitiveType getType() {
        return type;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void print(int indent) {
        super.print(indent);
        for (int i = 0; i <= indent; i++) {
            System.out.print("  ");
        }
        System.out.println("Type: " + type);
    }
}
