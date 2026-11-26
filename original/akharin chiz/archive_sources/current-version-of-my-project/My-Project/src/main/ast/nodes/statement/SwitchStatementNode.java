package main.ast.nodes.statement;

import main.ast.nodes.expression.ExpressionNode;
import main.visitor.ASTVisitor;

/**
 * Switch statement
 */
public class SwitchStatementNode extends StatementNode {
    private ExpressionNode expression;
    private StatementNode body;

    public SwitchStatementNode(ExpressionNode expression, StatementNode body) {
        this.expression = expression;
        this.body = body;
    }

    public ExpressionNode getExpression() {
        return expression;
    }

    public StatementNode getBody() {
        return body;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
