package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public class AssignmentExpressionNode extends ExpressionNode {
    private ExpressionNode left;
    private ExpressionNode right;
    private String operator;

    public AssignmentExpressionNode(int line, int column, ExpressionNode left, String operator, ExpressionNode right) {
        super(line, column);
        this.left = left;
        this.operator = operator;
        this.right = right;
    }

    public ExpressionNode getLeft() { return left; }
    public ExpressionNode getRight() { return right; }
    public String getOperator() { return operator; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
