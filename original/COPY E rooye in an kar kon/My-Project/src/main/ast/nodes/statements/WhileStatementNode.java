package main.ast.nodes.statements;

import main.visitor.IVisitor;
import main.ast.nodes.expressions.ExpressionNode;

public class WhileStatementNode extends IterationStatementNode {
    private ExpressionNode condition;
    private StatementNode statement;

    public WhileStatementNode(int line, int column, ExpressionNode condition, StatementNode statement) {
        super(line, column);
        this.condition = condition;
        this.statement = statement;
    }

    public ExpressionNode getCondition() { return condition; }
    public StatementNode getStatement() { return statement; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
