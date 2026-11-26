package main.ast.nodes.statements;

import main.visitor.IVisitor;
import main.ast.nodes.expressions.ExpressionNode;

public class ExpressionStatementNode extends StatementNode {
    private ExpressionNode expression; // Optional, can be null for empty statement (just semicolon)

    public ExpressionStatementNode(int line, int column, ExpressionNode expression) {
        super(line, column);
        this.expression = expression;
    }

    public ExpressionNode getExpression() { return expression; }
    public boolean hasExpression() { return expression != null; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
