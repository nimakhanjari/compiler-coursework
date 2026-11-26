package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;

public class DeclarationSpecifierNode extends ASTNode {
    public enum SpecifierType {
        TYPEDEF, TYPE_SPECIFIER, CONST
    }

    private SpecifierType type;
    private ASTNode specifier; // Can be a TypedefNode, TypeSpecifierNode, or ConstNode

    public DeclarationSpecifierNode(int line, int column, SpecifierType type, ASTNode specifier) {
        super(line, column);
        this.type = type;
        this.specifier = specifier;
    }

    public SpecifierType getType() { return type; }
    public ASTNode getSpecifier() { return specifier; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
