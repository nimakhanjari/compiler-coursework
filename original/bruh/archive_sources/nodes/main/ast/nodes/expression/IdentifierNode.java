package main.ast.nodes.expression;

import main.visitor.ASTVisitor;

/**
 * Identifier expression
 */
public class IdentifierNode extends ExpressionNode {
    private String name;

    public IdentifierNode(String name) {
        this.name = name;
        setLvalue(true); // Identifiers are lvalues
    }

    public String getName() {
        return name;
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
        System.out.println("ID: " + name);
    }
}
