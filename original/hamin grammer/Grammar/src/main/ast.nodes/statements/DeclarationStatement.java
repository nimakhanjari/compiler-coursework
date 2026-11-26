package main.ast.nodes.statements;

import main.ast.nodes.declaration.VariableDeclaration;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class DeclarationStatement extends Statement {
    private List<VariableDeclaration> declarations;

    public DeclarationStatement(int line, int column) {
        super(line, column);
        this.declarations = new ArrayList<>();
    }

    public List<VariableDeclaration> getDeclarations() {
        return declarations;
    }

    public void addDeclaration(VariableDeclaration declaration) {
        this.declarations.add(declaration);
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
