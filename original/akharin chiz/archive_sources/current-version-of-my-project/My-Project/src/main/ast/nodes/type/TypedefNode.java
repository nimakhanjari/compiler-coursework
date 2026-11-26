package main.ast.nodes.type;

import main.visitor.ASTVisitor;

/**
 * Typedef name node
 */
public class TypedefNode extends TypeNode {
    private String name;

    public TypedefNode(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
