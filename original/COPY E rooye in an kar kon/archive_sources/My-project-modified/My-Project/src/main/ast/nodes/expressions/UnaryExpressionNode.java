package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public class UnaryExpressionNode extends ExpressionNode {
    private ExpressionNode operand;
    private String operator;
    private boolean prefix;

    public UnaryExpressionNode(int line, int column, String operator, ExpressionNode operand, boolean prefix) {
        super(line, column);
        this.operator = operator;
        this.operand = operand;
        this.prefix = prefix;
    }

    public ExpressionNode getOperand() { return operand; }
    public String getOperator() { return operator; }
    public boolean isPrefix() { return prefix; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
