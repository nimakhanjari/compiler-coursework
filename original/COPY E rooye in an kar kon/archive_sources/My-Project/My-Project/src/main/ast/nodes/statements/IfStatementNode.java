package main.ast.nodes.statements;

import main.visitor.IVisitor;
import main.ast.nodes.expressions.ExpressionNode;

public class IfStatementNode extends SelectionStatementNode {
    private ExpressionNode condition;
    private StatementNode thenStatement;
    private StatementNode elseStatement; // Optional, can be null

    public IfStatementNode(int line, int column,
                           ExpressionNode condition,
                           StatementNode thenStatement,
                           StatementNode elseStatement) {
        super(line, column);
        this.condition = condition;
        this.thenStatement = thenStatement;
        this.elseStatement = elseStatement;
    }

    public ExpressionNode getCondition() { return condition; }
    public StatementNode getThenStatement() { return thenStatement; }
    public StatementNode getElseStatement() { return elseStatement; }
    public boolean hasElseStatement() { return elseStatement != null; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
