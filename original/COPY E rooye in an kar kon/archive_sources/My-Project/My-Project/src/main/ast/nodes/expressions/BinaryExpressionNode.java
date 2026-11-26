package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public class BinaryExpressionNode extends ExpressionNode {
    public enum BinaryOperator {
        MULTIPLY, DIVIDE, MODULO,
        ADD, SUBTRACT,
        LEFT_SHIFT, RIGHT_SHIFT,
        LESS, GREATER, LESS_EQUAL, GREATER_EQUAL,
        EQUAL, NOT_EQUAL,
        BITWISE_AND, BITWISE_XOR, BITWISE_OR
    }

    private ExpressionNode left;
    private ExpressionNode right;
    private BinaryOperator operator;

    public BinaryExpressionNode(int line, int column,
                                ExpressionNode left,
                                ExpressionNode right,
                                BinaryOperator operator) {
        super(line, column);
        this.left = left;
        this.right = right;
        this.operator = operator;
    }

    public ExpressionNode getLeft() { return left; }
    public ExpressionNode getRight() { return right; }
    public BinaryOperator getOperator() { return operator; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
