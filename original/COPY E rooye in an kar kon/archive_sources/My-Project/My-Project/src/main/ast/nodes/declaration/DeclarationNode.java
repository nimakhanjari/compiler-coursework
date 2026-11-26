package main.ast.nodes.declaration;

import main.ast.nodes.*;
import main.visitor.IVisitor;

public class DeclarationNode extends ExternalDeclarationNode {
    private DeclarationSpecifiersNode specifiers;
    private InitDeclaratorListNode initDeclaratorList;

    public DeclarationNode(int line, int column,
                           DeclarationSpecifiersNode specifiers,
                           InitDeclaratorListNode initDeclaratorList) {
        super(line, column);
        this.specifiers = specifiers;
        this.initDeclaratorList = initDeclaratorList;
    }

    public DeclarationSpecifiersNode getSpecifiers() { return specifiers; }
    public InitDeclaratorListNode getInitDeclaratorList() { return initDeclaratorList; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
