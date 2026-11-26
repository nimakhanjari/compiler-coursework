package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public class LogicalExpressionNode extends ExpressionNode {
    public enum LogicalOperator {
        AND, OR
    }

    private ExpressionNode left;
    private ExpressionNode right;
    private LogicalOperator operator;

    public LogicalExpressionNode(int line, int column,
                                 ExpressionNode left,
                                 ExpressionNode right,
                                 LogicalOperator operator) {
        super(line, column);
        this.left = left;
        this.right = right;
        this.operator = operator;
    }

    public ExpressionNode getLeft() { return left; }
    public ExpressionNode getRight() { return right; }
    public LogicalOperator getOperator() { return operator; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
