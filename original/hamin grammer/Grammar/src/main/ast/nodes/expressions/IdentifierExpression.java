package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public class IdentifierExpression extends Expression {
    private String name;

    public IdentifierExpression(int line, int column, String name) {
        super(line, column);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
