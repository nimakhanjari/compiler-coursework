package main.ast.nodes.expression.binary;

import main.ast.nodes.expression.ExpressionNode;
import main.visitor.ASTVisitor;
import java.util.List;

/**
 * Comma expression
 */
public class CommaExpressionNode extends ExpressionNode {
    private List<ExpressionNode> expressions;

    public CommaExpressionNode(List<ExpressionNode> expressions) {
        this.expressions = expressions;
    }

    public List<ExpressionNode> getExpressions() {
        return expressions;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
