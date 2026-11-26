package main.ast.nodes.statement;

import main.ast.nodes.expression.ExpressionNode;
import main.visitor.ASTVisitor;

/**
 * Expression statement
 */
public class ExpressionStatementNode extends StatementNode {
    private ExpressionNode expression;

    public ExpressionStatementNode(ExpressionNode expression) {
        this.expression = expression;
    }

    public ExpressionNode getExpression() {
        return expression;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void print(int indent) {
        super.print(indent);
        if (expression != null) {
            expression.print(indent + 1);
        }
    }
}
