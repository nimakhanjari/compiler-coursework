package ast.expression;

import visitor.ASTVisitor;

public class IdentifierExpression extends Expression {
    private final String name;

    public IdentifierExpression(int line, int column, String name) {
        super(line, column);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

