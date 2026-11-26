package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public class ConditionalExpressionNode extends ExpressionNode {
    private ExpressionNode condition;
    private ExpressionNode trueExpression;
    private ExpressionNode falseExpression;

    public ConditionalExpressionNode(int line, int column,
                                     ExpressionNode condition,
                                     ExpressionNode trueExpression,
                                     ExpressionNode falseExpression) {
        super(line, column);
        this.condition = condition;
        this.trueExpression = trueExpression;
        this.falseExpression = falseExpression;
    }

    public ExpressionNode getCondition() { return condition; }
    public ExpressionNode getTrueExpression() { return trueExpression; }
    public ExpressionNode getFalseExpression() { return falseExpression; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

