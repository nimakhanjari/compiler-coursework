package main.ast.nodes.statements;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import main.ast.nodes.declaration.DeclarationSpecifiersNode;
import main.ast.nodes.declaration.InitDeclaratorListNode;

public class ForDeclarationNode extends ASTNode {
    private DeclarationSpecifiersNode specifiers;
    private InitDeclaratorListNode declarators; // Optional, can be null

    public ForDeclarationNode(int line, int column,
                              DeclarationSpecifiersNode specifiers,
                              InitDeclaratorListNode declarators) {
        super(line, column);
        this.specifiers = specifiers;
        this.declarators = declarators;
    }

    public DeclarationSpecifiersNode getSpecifiers() { return specifiers; }
    public InitDeclaratorListNode getDeclarators() { return declarators; }
    public boolean hasDeclarators() { return declarators != null; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
