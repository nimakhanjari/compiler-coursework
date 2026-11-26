package main.ast.nodes.statements;

import main.ast.nodes.expressions.Expression;
import main.visitor.IVisitor;

public class IfStatement extends Statement {
    private Expression condition;
    private Statement thenBody;
    private Statement elseBody; // Can be null

    public IfStatement(int line, int column, Expression condition,
                       Statement thenBody, Statement elseBody) {
        super(line, column);
        this.condition = condition;
        this.thenBody = thenBody;
        this.elseBody = elseBody;
    }

    public Expression getCondition() {
        return condition;
    }

    public Statement getThenBody() {
        return thenBody;
    }

    public Statement getElseBody() {
        return elseBody;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
