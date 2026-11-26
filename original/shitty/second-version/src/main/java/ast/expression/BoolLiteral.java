package ast.expression;

import visitor.ASTVisitor;

public class BoolLiteral extends Expression {
    private final boolean value;

    public BoolLiteral(int line, int column, boolean value) {
        super(line, column);
        this.value = value;
    }

    public boolean getValue() {
        return value;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

