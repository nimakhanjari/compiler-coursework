package main.ast.nodes.function;

import main.ast.nodes.ExternalDeclarationNode;
import main.ast.nodes.declaration.DeclarationSpecifierNode;
import main.ast.nodes.declaration.DeclaratorNode;
import main.ast.nodes.declaration.DeclarationNode;
import main.ast.nodes.statement.CompoundStatementNode;
import main.visitor.ASTVisitor;
import java.util.List;

/**
 * Function definition
 */
public class FunctionDefNode extends ExternalDeclarationNode {
    private List<DeclarationSpecifierNode> specifiers;
    private DeclaratorNode declarator;
    private List<DeclarationNode> declarations; // K&R style parameter declarations
    private CompoundStatementNode body;

    public FunctionDefNode(List<DeclarationSpecifierNode> specifiers,
                           DeclaratorNode declarator,
                           List<DeclarationNode> declarations,
                           CompoundStatementNode body) {
        this.specifiers = specifiers;
        this.declarator = declarator;
        this.declarations = declarations;
        this.body = body;
    }

    public List<DeclarationSpecifierNode> getSpecifiers() {
        return specifiers;
    }

    public DeclaratorNode getDeclarator() {
        return declarator;
    }

    public List<DeclarationNode> getDeclarations() {
        return declarations;
    }

    public CompoundStatementNode getBody() {
        return body;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void print(int indent) {
        super.print(indent);
        if (specifiers != null) {
            for (DeclarationSpecifierNode spec : specifiers) {
                spec.print(indent + 1);
            }
        }
        declarator.print(indent + 1);
        body.print(indent + 1);
    }
}
