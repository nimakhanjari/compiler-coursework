package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.ast.nodes.statements.BlockStatement;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class FunctionDeclaration extends ASTNode {
    private Type returnType;
    private String identifier;
    private List<Parameter> parameters;
    private BlockStatement body; // Can be null for forward declarations

    public FunctionDeclaration(int line, int column,
                               Type returnType, String identifier) {
        super(line, column);
        this.returnType = returnType;
        this.identifier = identifier;
        this.parameters = new ArrayList<>();
        this.body = null;
    }

    public Type getReturnType() {
        return returnType;
    }

    public String getIdentifier() {
        return identifier;
    }

    public List<Parameter> getParameters() {
        return parameters;
    }

    public void addParameter(Parameter parameter) {
        this.parameters.add(parameter);
    }

    public BlockStatement getBody() {
        return body;
    }

    public void setBody(BlockStatement body) {
        this.body = body;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
