package main.ast.nodes.statement;

import main.ast.nodes.expression.ExpressionNode;
import main.visitor.ASTVisitor;

/**
 * Do-while statement
 */
public class DoWhileStatementNode extends StatementNode {
    private StatementNode body;
    private ExpressionNode condition;

    public DoWhileStatementNode(StatementNode body, ExpressionNode condition) {
        this.body = body;
        this.condition = condition;
    }

    public StatementNode getBody() {
        return body;
    }

    public ExpressionNode getCondition() {
        return condition;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
