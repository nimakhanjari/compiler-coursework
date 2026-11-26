package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import java.util.List;

public class StructDeclarationNode extends ASTNode {
    private List<SpecifierQualifierNode> specifiers;
    private List<StructDeclaratorNode> declarators;

    public StructDeclarationNode(List<SpecifierQualifierNode> specifiers, List<StructDeclaratorNode> declarators) {
        this.specifiers = specifiers;
        this.declarators = declarators;
    }

    // Getters
    public List<SpecifierQualifierNode> getSpecifiers() { return specifiers; }
    public List<StructDeclaratorNode> getDeclarators() { return declarators; }
}
