package main.ast.nodes.expressions;

import main.ast.nodes.ASTNode;

public abstract class Expression extends ASTNode {
    public Expression(int line, int column) {
        super(line, column);
    }
}
