package main.ast.nodes.declaration;

import main.ast.nodes.type.DeclarationSpecifiersNode;
import main.ast.nodes.declaration.DeclaratorNode;
import main.ast.nodes.declaration.DeclarationListNode;
import main.ast.nodes.statements.CompoundStatementNode;
import main.visitor.IVisitor;

public class FunctionDefinitionNode extends ExternalDeclarationNode {
    private DeclarationSpecifiersNode declarationSpecifiers;
    private DeclaratorNode declarator;
    private DeclarationListNode declarationList;
    private CompoundStatementNode compoundStatement;

    public FunctionDefinitionNode(int line, int column, DeclarationSpecifiersNode declarationSpecifiers,
                                  DeclaratorNode declarator, DeclarationListNode declarationList,
                                  CompoundStatementNode compoundStatement) {
        super(line, column);
        this.declarationSpecifiers = declarationSpecifiers;
        this.declarator = declarator;
        this.declarationList = declarationList;
        this.compoundStatement = compoundStatement;
    }

    public DeclarationSpecifiersNode getDeclarationSpecifiers() { return declarationSpecifiers; }
    public DeclaratorNode getDeclarator() { return declarator; }
    public DeclarationListNode getDeclarationList() { return declarationList; }
    public CompoundStatementNode getCompoundStatement() { return compoundStatement; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
