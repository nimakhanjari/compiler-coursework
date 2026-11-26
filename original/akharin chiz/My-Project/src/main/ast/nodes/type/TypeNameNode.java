package main.ast.nodes.type;

import main.ast.nodes.ASTNode;
import main.ast.nodes.declaration.AbstractDeclaratorNode;
import main.ast.nodes.declaration.SpecifierQualifierNode;
import java.util.List;

public class TypeNameNode extends ASTNode {
    private List<SpecifierQualifierNode> specifiers;
    private AbstractDeclaratorNode abstractDeclarator;
    private String name;

    // Constructor for simple type name (like typedef name)
    public TypeNameNode(String name) {
        this.name = name;
        this.specifiers = null;
        this.abstractDeclarator = null;
    }

    // Constructor for complex type name
    public TypeNameNode(List<SpecifierQualifierNode> specifiers, AbstractDeclaratorNode abstractDeclarator) {
        this.specifiers = specifiers;
        this.abstractDeclarator = abstractDeclarator;
        this.name = null;
    }

    // Getters
    public List<SpecifierQualifierNode> getSpecifiers() { return specifiers; }
    public AbstractDeclaratorNode getAbstractDeclarator() { return abstractDeclarator; }
    public String getName() { return name; }
}
