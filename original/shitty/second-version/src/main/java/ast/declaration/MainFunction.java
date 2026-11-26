package ast.declaration;

import visitor.ASTVisitor;

public class MainFunction extends FunctionDeclaration {
    public MainFunction(int line, int column) {
        super(line, column, "main");
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

