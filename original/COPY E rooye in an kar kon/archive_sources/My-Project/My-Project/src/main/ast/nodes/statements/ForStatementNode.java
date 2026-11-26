package main.ast.nodes.statements;

import main.visitor.IVisitor;

public class ForStatementNode extends IterationStatementNode {
    private ForConditionNode condition;
    private StatementNode statement;

    public ForStatementNode(int line, int column, ForConditionNode condition, StatementNode statement) {
        super(line, column);
        this.condition = condition;
        this.statement = statement;
    }

    public ForConditionNode getCondition() { return condition; }
    public StatementNode getStatement() { return statement; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
