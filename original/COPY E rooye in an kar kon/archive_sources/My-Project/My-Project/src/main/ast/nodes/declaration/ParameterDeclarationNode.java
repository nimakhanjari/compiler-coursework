package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import main.ast.nodes.type.AbstractDeclaratorNode;

public class ParameterDeclarationNode extends ASTNode {
    private DeclarationSpecifiersNode specifiers;
    private ASTNode declarator; // Can be DeclaratorNode or AbstractDeclaratorNode or null

    public ParameterDeclarationNode(int line, int column,
                                    DeclarationSpecifiersNode specifiers,
                                    ASTNode declarator) {
        super(line, column);
        this.specifiers = specifiers;
        this.declarator = declarator;
    }

    public DeclarationSpecifiersNode getSpecifiers() { return specifiers; }
    public ASTNode getDeclarator() { return declarator; }
    public boolean hasDeclarator() { return declarator != null; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
