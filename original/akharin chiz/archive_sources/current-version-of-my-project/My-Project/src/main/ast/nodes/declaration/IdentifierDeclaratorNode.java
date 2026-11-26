package main.ast.nodes.declaration;

import main.visitor.ASTVisitor;

/**
 * Identifier declarator
 */
public class IdentifierDeclaratorNode extends DirectDeclaratorNode {
    private String identifier;

    public IdentifierDeclaratorNode(String identifier) {
        this.identifier = identifier;
    }

    public String getIdentifier() {
        return identifier;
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
        System.out.println("ID: " + identifier);
    }
}
