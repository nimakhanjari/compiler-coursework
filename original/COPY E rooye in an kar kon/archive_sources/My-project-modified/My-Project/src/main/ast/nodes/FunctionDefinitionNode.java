package main.ast.nodes;

import main.ast.nodes.declaration.DeclarationSpecifiersNode;
import main.ast.nodes.declaration.DeclaratorNode;
import main.ast.nodes.statements.CompoundStatementNode;
import main.visitor.IVisitor;

public class FunctionDefinitionNode extends ExternalDeclarationNode {
    private DeclarationSpecifiersNode specifiers;
    private DeclaratorNode declarator;
    private CompoundStatementNode body;

    public FunctionDefinitionNode(int line, int column,
                                  DeclarationSpecifiersNode specifiers,
                                  DeclaratorNode declarator,
                                  CompoundStatementNode body) {
        super(line, column);
        this.specifiers = specifiers;
        this.declarator = declarator;
        this.body = body;
    }

    public DeclarationSpecifiersNode getSpecifiers() {
        return specifiers;
    }

    public void setSpecifiers(DeclarationSpecifiersNode specifiers) {
        this.specifiers = specifiers;
    }

    public DeclaratorNode getDeclarator() {
        return declarator;
    }

    public void setDeclarator(DeclaratorNode declarator) {
        this.declarator = declarator;
    }

    public CompoundStatementNode getBody() {
        return body;
    }

    public void setBody(CompoundStatementNode body) {
        this.body = body;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

