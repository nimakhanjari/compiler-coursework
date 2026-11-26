package main.ast.nodes.statements;

import main.visitor.IVisitor;
import main.ast.nodes.expressions.ExpressionNode;

public class DoWhileStatementNode extends IterationStatementNode {
    private StatementNode statement;
    private ExpressionNode condition;

    public DoWhileStatementNode(int line, int column, StatementNode statement, ExpressionNode condition) {
        super(line, column);
        this.statement = statement;
        this.condition = condition;
    }

    public StatementNode getStatement() { return statement; }
    public ExpressionNode getCondition() { return condition; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
