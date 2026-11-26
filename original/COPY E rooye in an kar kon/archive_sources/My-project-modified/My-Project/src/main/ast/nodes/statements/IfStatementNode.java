package main.ast.nodes.statements;

import main.ast.nodes.expressions.ExpressionNode;
import main.visitor.IVisitor;

public class WhileStatementNode extends StatementNode {
    private ExpressionNode condition;
    private StatementNode body;

    public WhileStatementNode(int line, int column, ExpressionNode condition, StatementNode body) {
        super(line, column);
        this.condition = condition;
        this.body = body;
    }

    public ExpressionNode getCondition() { return condition; }
    public StatementNode getBody() { return body; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}


