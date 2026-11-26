package ast.declaration;

import ast.ASTNode;
import visitor.ASTVisitor;

import java.util.ArrayList;
import java.util.List;

public class Program extends ASTNode {
    private final List<FunctionDeclaration> functions;
    private MainFunction mainFunction;

    public Program(int line, int column) {
        super(line, column);
        this.functions = new ArrayList<>();
    }

    public void addFunction(FunctionDeclaration function) {
        functions.add(function);
    }

    public void setMainFunction(MainFunction mainFunction) {
        this.mainFunction = mainFunction;
    }

    public List<FunctionDeclaration> getFunctions() {
        return functions;
    }

    public MainFunction getMainFunction() {
        return mainFunction;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
