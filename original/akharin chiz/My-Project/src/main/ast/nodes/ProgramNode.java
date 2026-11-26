package main.ast.nodes;

import main.visitor.ASTVisitor;
import java.util.ArrayList;
import java.util.List;

/**
 * Root node of the AST representing the entire program
 */
public class ProgramNode extends ASTNode {
    private List<ExternalDeclarationNode> declarations;

    public ProgramNode() {
        this.declarations = new ArrayList<>();
    }

    public void addDeclaration(ExternalDeclarationNode declaration) {
        declarations.add(declaration);
    }

    public List<ExternalDeclarationNode> getDeclarations() {
        return declarations;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void print(int indent) {
        super.print(indent);
        for (ExternalDeclarationNode decl : declarations) {
            decl.print(indent + 1);
        }
    }
}

