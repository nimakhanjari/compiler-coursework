package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;

public class TypeSpecifierNode extends ASTNode {
    // Can be primitive type or identifier for user-defined types
    private ASTNode typeSpecifier; // PrimitiveTypeNode or UserTypeNode

    public TypeSpecifierNode(int line, int column, ASTNode typeSpecifier) {
        super(line, column);
        this.typeSpecifier = typeSpecifier;
    }

    public ASTNode getTypeSpecifier() { return typeSpecifier; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
