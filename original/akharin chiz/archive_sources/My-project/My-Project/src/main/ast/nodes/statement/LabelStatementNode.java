package main.ast.nodes.statement;

import main.visitor.ASTVisitor;

/**
 * Label statement
 */
public class LabelStatementNode extends StatementNode {
    private String label;
    private StatementNode statement;

    public LabelStatementNode(String label, StatementNode statement) {
        this.label = label;
        this.statement = statement;
    }

    public String getLabel() {
        return label;
    }

    public StatementNode getStatement() {
        return statement;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
