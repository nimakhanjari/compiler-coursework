package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;

public class Parameter extends ASTNode {
    private Type type;
    private String identifier; // Can be null for unnamed parameters

    public Parameter(int line, int column, Type type, String identifier) {
        super(line, column);
        this.type = type;
        this.identifier = identifier;
    }

    public Type getType() {
        return type;
    }

    public String getIdentifier() {
        return identifier;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
