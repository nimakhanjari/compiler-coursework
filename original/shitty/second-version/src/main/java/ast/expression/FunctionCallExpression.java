package ast.expression;

import visitor.ASTVisitor;

public class FunctionCallExpression extends Expression {
    private final String name;

    public FunctionCallExpression(int line, int column, String name) {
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
