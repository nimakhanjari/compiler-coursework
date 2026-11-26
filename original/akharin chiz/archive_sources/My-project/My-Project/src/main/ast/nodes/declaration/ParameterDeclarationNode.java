package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import java.util.List;

public class ParameterDeclarationNode extends ASTNode {
    private List<DeclarationSpecifierNode> specifiers;
    private DeclaratorNode declarator;

    public ParameterDeclarationNode(List<DeclarationSpecifierNode> specifiers, DeclaratorNode declarator) {
        this.specifiers = specifiers;
        this.declarator = declarator;
    }

    // Getters
    public List<DeclarationSpecifierNode> getSpecifiers() { return specifiers; }
    public DeclaratorNode getDeclarator() { return declarator; }
}
