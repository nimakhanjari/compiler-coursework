package main.ast.nodes.expression;

import main.visitor.ASTVisitor;

/**
 * Conditional (ternary) expression
 */
public class ConditionalExpressionNode extends ExpressionNode {
    private ExpressionNode condition;
    private ExpressionNode trueExpression;
    private ExpressionNode falseExpression;

    public ConditionalExpressionNode(ExpressionNode condition,
                                     ExpressionNode trueExpression,
                                     ExpressionNode falseExpression) {
        this.condition = condition;
        this.trueExpression = trueExpression;
        this.falseExpression = falseExpression;
    }

    public ExpressionNode getCondition() {
        return condition;
    }

    public ExpressionNode getTrueExpression() {
        return trueExpression;
    }

    public ExpressionNode getFalseExpression() {
        return falseExpression;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
