package ast.statement;

import ast.ASTNode;

public abstract class Statement extends ASTNode {
    public Statement(int line, int column) {
        super(line, column);
    }
}

