package main.ast.nodes.statement;

import main.ast.nodes.expression.ExpressionNode;
import main.visitor.ASTVisitor;

/**
 * If statement
 */
public class IfStatementNode extends StatementNode {
    private ExpressionNode condition;
    private StatementNode thenStatement;
    private StatementNode elseStatement;

    public IfStatementNode(ExpressionNode condition,
                           StatementNode thenStatement,
                           StatementNode elseStatement) {
        this.condition = condition;
        this.thenStatement = thenStatement;
        this.elseStatement = elseStatement;
    }

    public ExpressionNode getCondition() {
        return condition;
    }

    public StatementNode getThenStatement() {
        return thenStatement;
    }

    public StatementNode getElseStatement() {
        return elseStatement;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void print(int indent) {
        super.print(indent);
        condition.print(indent + 1);
        thenStatement.print(indent + 1);
        if (elseStatement != null) {
            elseStatement.print(indent + 1);
        }
    }
}
