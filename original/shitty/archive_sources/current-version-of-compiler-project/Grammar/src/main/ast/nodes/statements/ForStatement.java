package main.ast.nodes.statements;

import main.ast.nodes.expressions.Expression;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class ForStatement extends Statement {
    private Statement initialization; // Can be declaration or expression
    private Expression condition; // Can be null
    private List<Expression> updates;
    private Statement body;

    public ForStatement(int line, int column,
                        Statement initialization,
                        Expression condition,
                        Statement body) {
        super(line, column);
        this.initialization = initialization;
        this.condition = condition;
        this.updates = new ArrayList<>();
        this.body = body;
    }

    public Statement getInitialization() {
        return initialization;
    }

    public Expression getCondition() {
        return condition;
    }

    public List<Expression> getUpdates() {
        return updates;
    }

    public void addUpdate(Expression update) {
        this.updates.add(update);
    }

    public Statement getBody() {
        return body;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
