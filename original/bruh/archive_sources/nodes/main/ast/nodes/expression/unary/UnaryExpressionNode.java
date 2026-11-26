package main.ast.nodes.expression.unary;

import main.ast.nodes.expression.ExpressionNode;
import main.visitor.ASTVisitor;

/**
 * Unary expression
 */
public class UnaryExpressionNode extends ExpressionNode {
    public enum UnaryOperator {
        PLUS, MINUS, NOT, BITWISE_NOT,
        ADDRESS_OF, DEREFERENCE
    }

    private ExpressionNode operand;
    private UnaryOperator operator;

    public UnaryExpressionNode(ExpressionNode operand, UnaryOperator operator) {
        this.operand = operand;
        this.operator = operator;

        // Dereference results in lvalue
        if (operator == UnaryOperator.DEREFERENCE) {
            setLvalue(true);
        }
    }

    public ExpressionNode getOperand() {
        return operand;
    }

    public UnaryOperator getOperator() {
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
        System.out.println("UnaryOp: " + operator);
        operand.print(indent + 1);
    }
}
