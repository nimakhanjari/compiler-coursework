package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;

public class ParameterDeclarationNode extends ASTNode {
    private DeclarationSpecifiersNode declarationSpecifiers;
    private DeclaratorNode declarator;

    public ParameterDeclarationNode(int line, int column,
                                    DeclarationSpecifiersNode declarationSpecifiers,
                                    DeclaratorNode declarator) {
        super(line, column);
        this.declarationSpecifiers = declarationSpecifiers;
        this.declarator = declarator;
    }

    public DeclarationSpecifiersNode getDeclarationSpecifiers() { return declarationSpecifiers; }
    public DeclaratorNode getDeclarator() { return declarator; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
