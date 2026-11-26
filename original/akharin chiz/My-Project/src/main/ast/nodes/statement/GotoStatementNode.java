package main.ast.nodes.statement;

import main.visitor.ASTVisitor;

/**
 * Goto statement
 */
public class GotoStatementNode extends StatementNode {
    private String label;

    public GotoStatementNode(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
