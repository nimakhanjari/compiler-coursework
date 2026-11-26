package main.ast.nodes.statements;

import main.ast.nodes.expressions.ExpressionNode;
import main.visitor.IVisitor;

public class ReturnStatementNode extends StatementNode {
    private ExpressionNode expression;

    public ReturnStatementNode(int line, int column, ExpressionNode expression) {
        super(line, column);
        this.expression = expression;
    }

    public ExpressionNode getExpression() { return expression; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

