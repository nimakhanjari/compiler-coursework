package main.ast.nodes.type;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;

public class TypeNameNode extends ASTNode {
    private SpecifierQualifierListNode specifiers;
    private AbstractDeclaratorNode abstractDeclarator; // Optional, can be null

    public TypeNameNode(int line, int column,
                        SpecifierQualifierListNode specifiers,
                        AbstractDeclaratorNode abstractDeclarator) {
        super(line, column);
        this.specifiers = specifiers;
        this.abstractDeclarator = abstractDeclarator;
    }

    public SpecifierQualifierListNode getSpecifiers() { return specifiers; }
    public AbstractDeclaratorNode getAbstractDeclarator() { return abstractDeclarator; }
    public boolean hasAbstractDeclarator() { return abstractDeclarator != null; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
