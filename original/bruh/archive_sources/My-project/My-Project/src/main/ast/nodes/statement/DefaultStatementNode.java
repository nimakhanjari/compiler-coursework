package main.ast.nodes.statement;

import main.visitor.ASTVisitor;

/**
 * Default statement
 */
public class DefaultStatementNode extends StatementNode {
    private StatementNode statement;

    public DefaultStatementNode(StatementNode statement) {
        this.statement = statement;
    }

    public StatementNode getStatement() {
        return statement;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
