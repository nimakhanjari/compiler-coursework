package main.ast.nodes;

import main.ast.nodes.statements.Statement;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class Program extends ASTNode {
    private List<Statement> statements;

    public Program(int line, int column) {
        super(line, column);
        this.statements = new ArrayList<>();
    }

    public List<Statement> getStatements() {
        return statements;
    }

    public void addStatement(Statement statement) {
        this.statements.add(statement);
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

