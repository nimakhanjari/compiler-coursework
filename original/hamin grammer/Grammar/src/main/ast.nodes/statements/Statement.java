package main.ast.nodes.statements;

import main.ast.nodes.ASTNode;

public abstract class Statement extends ASTNode {
    public Statement(int line, int column) {
        super(line, column);
    }
}
