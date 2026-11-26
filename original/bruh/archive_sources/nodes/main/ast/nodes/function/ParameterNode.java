package main.ast.nodes.function;

import main.ast.nodes.ASTNode;
import main.ast.nodes.declaration.DeclarationSpecifierNode;
import main.ast.nodes.declaration.DeclaratorNode;
import main.ast.nodes.declaration.AbstractDeclaratorNode;
import main.visitor.ASTVisitor;
import java.util.List;

/**
 * Function parameter
 */
public class ParameterNode extends ASTNode {
    private List<DeclarationSpecifierNode> specifiers;
    private DeclaratorNode declarator;
    private AbstractDeclaratorNode abstractDeclarator;

    public ParameterNode(List<DeclarationSpecifierNode> specifiers,
                         DeclaratorNode declarator) {
        this.specifiers = specifiers;
        this.declarator = declarator;
    }

    public ParameterNode(List<DeclarationSpecifierNode> specifiers,
                         AbstractDeclaratorNode abstractDeclarator) {
        this.specifiers = specifiers;
        this.abstractDeclarator = abstractDeclarator;
    }

    public List<DeclarationSpecifierNode> getSpecifiers() {
        return specifiers;
    }

    public DeclaratorNode getDeclarator() {
        return declarator;
    }

    public AbstractDeclaratorNode getAbstractDeclarator() {
        return abstractDeclarator;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
