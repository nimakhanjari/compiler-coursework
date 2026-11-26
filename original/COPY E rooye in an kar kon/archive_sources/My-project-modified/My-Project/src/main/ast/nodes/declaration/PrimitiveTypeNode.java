package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;

public class PrimitiveTypeNode extends ASTNode {
    public enum PrimitiveType {
        VOID, CHAR, SHORT, INT, LONG, FLOAT, DOUBLE, SIGNED, UNSIGNED, BOOL
    }

    private PrimitiveType type;

    public PrimitiveTypeNode(int line, int column, PrimitiveType type) {
        super(line, column);
        this.type = type;
    }

    public PrimitiveType getType() { return type; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
