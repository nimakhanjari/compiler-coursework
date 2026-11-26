package main.ast.nodes.statements;

import main.ast.nodes.expressions.Expression;
import main.visitor.IVisitor;

public class DoWhileStatement extends Statement {
    private Statement body;
    private Expression condition;

    public DoWhileStatement(int line, int column, Statement body, Expression condition) {
        super(line, column);
        this.body = body;
        this.condition = condition;
    }

    public Statement getBody() {
        return body;
    }

    public Expression getCondition() {
        return condition;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
