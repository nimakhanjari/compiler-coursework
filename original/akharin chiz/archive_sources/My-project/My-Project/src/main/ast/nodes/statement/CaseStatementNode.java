package main.ast.nodes.statement;

import main.ast.nodes.expression.ExpressionNode;
import main.visitor.ASTVisitor;

/**
 * Case statement
 */
public class CaseStatementNode extends StatementNode {
    private ExpressionNode value;
    private StatementNode statement;

    public CaseStatementNode(ExpressionNode value, StatementNode statement) {
        this.value = value;
        this.statement = statement;
    }

    public ExpressionNode getValue() {
        return value;
    }

    public StatementNode getStatement() {
        return statement;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
