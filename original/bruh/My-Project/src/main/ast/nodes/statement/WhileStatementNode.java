package main.ast.nodes.statement;

import main.ast.nodes.expression.ExpressionNode;
import main.visitor.ASTVisitor;

/**
 * While statement
 */
public class WhileStatementNode extends StatementNode {
    private ExpressionNode condition;
    private StatementNode body;

    public WhileStatementNode(ExpressionNode condition, StatementNode body) {
        this.condition = condition;
        this.body = body;
    }

    public ExpressionNode getCondition() {
        return condition;
    }

    public StatementNode getBody() {
        return body;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void print(int indent) {
        super.print(indent);
        condition.print(indent + 1);
        body.print(indent + 1);
    }
}
