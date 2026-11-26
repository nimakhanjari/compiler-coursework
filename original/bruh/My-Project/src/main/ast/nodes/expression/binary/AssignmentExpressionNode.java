package main.ast.nodes.expression.binary;

import main.ast.nodes.expression.ExpressionNode;
import main.visitor.ASTVisitor;

/**
 * Assignment expression
 */
public class AssignmentExpressionNode extends ExpressionNode {
    public enum AssignmentOperator {
        ASSIGN, MUL_ASSIGN, DIV_ASSIGN, MOD_ASSIGN,
        ADD_ASSIGN, SUB_ASSIGN, LEFT_ASSIGN, RIGHT_ASSIGN,
        AND_ASSIGN, XOR_ASSIGN, OR_ASSIGN
    }

    private ExpressionNode left;
    private ExpressionNode right;
    private AssignmentOperator operator;

    public AssignmentExpressionNode(ExpressionNode left, ExpressionNode right,
                                    AssignmentOperator operator) {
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

    public AssignmentOperator getOperator() {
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
        System.out.println("AssignOp: " + operator);
        left.print(indent + 1);
        right.print(indent + 1);
    }
}
