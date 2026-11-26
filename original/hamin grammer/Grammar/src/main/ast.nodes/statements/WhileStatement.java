package main.ast.nodes.statements;

import main.ast.nodes.expressions.Expression;
import main.visitor.IVisitor;

public class WhileStatement extends Statement {
    private Expression condition;
    private Statement body;

    public WhileStatement(int line, int column, Expression condition, Statement body) {
        super(line, column);
        this.condition = condition;
        this.body = body;
    }

    public Expression getCondition() {
        return condition;
    }

    public Statement getBody() {
        return body;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
