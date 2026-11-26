package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.ast.nodes.expressions.Expression;
import main.visitor.IVisitor;

public class VariableDeclaration extends ASTNode {
    private Type type;
    private String identifier;
    private Expression initialValue; // Can be null

    public VariableDeclaration(int line, int column,
                               Type type, String identifier,
                               Expression initialValue) {
        super(line, column);
        this.type = type;
        this.identifier = identifier;
        this.initialValue = initialValue;
    }

    public Type getType() {
        return type;
    }

    public String getIdentifier() {
        return identifier;
    }

    public Expression getInitialValue() {
        return initialValue;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
