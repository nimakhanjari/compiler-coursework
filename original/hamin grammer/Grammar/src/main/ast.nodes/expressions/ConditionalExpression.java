package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public class ConditionalExpression extends Expression {
    private Expression condition;
    private Expression thenExpr;
    private Expression elseExpr;

    public ConditionalExpression(int line, int column,
                                 Expression condition,
                                 Expression thenExpr,
                                 Expression elseExpr) {
        super(line, column);
        this.condition = condition;
        this.thenExpr = thenExpr;
        this.elseExpr = elseExpr;
    }

    public Expression getCondition() {
        return condition;
    }

    public Expression getThenExpr() {
        return thenExpr;
    }

    public Expression getElseExpr() {
        return elseExpr;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
