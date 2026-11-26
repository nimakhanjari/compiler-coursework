package ast.declaration;

import ast.ASTNode;
import ast.statement.Statement;
import visitor.ASTVisitor;

import java.util.ArrayList;
import java.util.List;

public class FunctionDeclaration extends ASTNode {
    private final String name;
    private final List<Statement> body;

    public FunctionDeclaration(int line, int column, String name) {
        super(line, column);
        this.name = name;
        this.body = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addStatement(Statement statement) {
        body.add(statement);
    }

    public List<Statement> getBody() {
        return body;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

