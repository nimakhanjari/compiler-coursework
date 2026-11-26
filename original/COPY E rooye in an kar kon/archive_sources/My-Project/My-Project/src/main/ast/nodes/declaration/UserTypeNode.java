package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import main.ast.nodes.expressions.IdentifierNode;

public class UserTypeNode extends ASTNode {
    private IdentifierNode name;

    public UserTypeNode(int line, int column, IdentifierNode name) {
        super(line, column);
        this.name = name;
    }

    public IdentifierNode getName() { return name; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
