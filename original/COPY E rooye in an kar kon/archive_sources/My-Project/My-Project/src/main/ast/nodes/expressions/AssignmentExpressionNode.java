package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public class AssignmentExpressionNode extends ExpressionNode {
    public enum AssignmentOperator {
        ASSIGN,
        MULTIPLY_ASSIGN, DIVIDE_ASSIGN, MODULO_ASSIGN,
        ADD_ASSIGN, SUBTRACT_ASSIGN,
        LEFT_SHIFT_ASSIGN, RIGHT_SHIFT_ASSIGN,
        BITWISE_AND_ASSIGN, BITWISE_XOR_ASSIGN, BITWISE_OR_ASSIGN
    }

    private ExpressionNode left;
    private ExpressionNode right;
    private AssignmentOperator operator;

    public AssignmentExpressionNode(int line, int column,
                                    ExpressionNode left,
                                    ExpressionNode right,
                                    AssignmentOperator operator) {
        super(line, column);
        this.left = left;
        this.right = right;
        this.operator = operator;
    }

    public ExpressionNode getLeft() { return left; }
    public ExpressionNode getRight() { return right; }
    public AssignmentOperator getOperator() { return operator; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

