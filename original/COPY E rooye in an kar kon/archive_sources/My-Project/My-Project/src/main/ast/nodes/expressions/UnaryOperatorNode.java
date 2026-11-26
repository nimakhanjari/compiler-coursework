package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public class UnaryOperatorNode extends ExpressionNode {
    public enum UnaryOperator {
        ADDRESS, DEREFERENCE, PLUS, MINUS, BITWISE_NOT, LOGICAL_NOT
    }

    private UnaryOperator operator;
    private ExpressionNode operand;

    public UnaryOperatorNode(int line, int column, UnaryOperator operator, ExpressionNode operand) {
        super(line, column);
        this.operator = operator;
        this.operand = operand;
    }

    public UnaryOperator getOperator() { return operator; }
    public ExpressionNode getOperand() { return operand; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
