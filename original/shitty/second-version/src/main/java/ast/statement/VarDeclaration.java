package ast.statement;

import ast.type.Type;
import visitor.ASTVisitor;

public class VarDeclaration extends Statement {
    private final Type type;
    private final String name;

    public VarDeclaration(int line, int column, Type type, String name) {
        super(line, column);
        this.type = type;
        this.name = name;
    }

    public Type getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

