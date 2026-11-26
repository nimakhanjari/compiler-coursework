package main.ast.nodes.expression.binary;

import main.ast.nodes.expression.ExpressionNode;
import main.visitor.ASTVisitor;

/**
 * Binary expression
 */
public class BinaryExpressionNode extends ExpressionNode {
    public enum BinaryOperator {
        ADD, SUB, MUL, DIV, MOD,
        LT, GT, LE, GE, EQ, NE,
        BITWISE_AND, BITWISE_OR, BITWISE_XOR,
        LOGICAL_AND, LOGICAL_OR,
        SHIFT_LEFT, SHIFT_RIGHT,
        ARRAY_ACCESS, MEMBER_ACCESS, PTR_MEMBER_ACCESS
    }

    private ExpressionNode left;
    private ExpressionNode right;
    private BinaryOperator operator;

    public BinaryExpressionNode(ExpressionNode left, ExpressionNode right,
                                BinaryOperator operator) {
        this.left = left;
        this.right = right;
        this.operator = operator;
    }

    public ExpressionNode getLeft() {
        return left;
    }

    public ExpressionNode getRight() {
        return right;
    }

    public BinaryOperator getOperator() {
        return operator;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void print(int indent) {
        super.print(indent);
        for (int i = 0; i <= indent; i++) {
            System.out.print("  ");
        }
        System.out.println("Op: " + operator);
        left.print(indent + 1);
        right.print(indent + 1);
    }
}
