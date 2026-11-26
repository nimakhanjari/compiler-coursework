package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public class PrefixOperatorNode extends ExpressionNode {
    public enum PrefixOperator {
        INCREMENT, DECREMENT, SIZEOF
    }

    private PrefixOperator operator;
    private ExpressionNode operand;

    public PrefixOperatorNode(int line, int column, PrefixOperator operator, ExpressionNode operand) {
        super(line, column);
        this.operator = operator;
        this.operand = operand;
    }

    public PrefixOperator getOperator() { return operator; }
    public ExpressionNode getOperand() { return operand; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
