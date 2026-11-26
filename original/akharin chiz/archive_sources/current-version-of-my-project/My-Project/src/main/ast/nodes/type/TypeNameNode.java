package main.ast.nodes.type;

import main.ast.nodes.ASTNode;
import main.ast.nodes.declaration.DeclarationSpecifierNode;
import main.ast.nodes.declaration.AbstractDeclaratorNode;
import main.visitor.ASTVisitor;
import java.util.List;

/**
 * Type name (used in casts, sizeof, etc.)
 */
public class TypeNameNode extends ASTNode {
    private List<DeclarationSpecifierNode> specifiers;
    private AbstractDeclaratorNode abstractDeclarator;

    public TypeNameNode(List<DeclarationSpecifierNode> specifiers,
                        AbstractDeclaratorNode abstractDeclarator) {
        this.specifiers = specifiers;
        this.abstractDeclarator = abstractDeclarator;
    }

    public List<DeclarationSpecifierNode> getSpecifiers() {
        return specifiers;
    }

    public AbstractDeclaratorNode getAbstractDeclarator() {
        return abstractDeclarator;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
