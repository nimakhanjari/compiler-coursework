package main.ast.nodes.statements;

import main.ast.nodes.ASTNode;

public abstract class StatementNode extends ASTNode {
    public StatementNode(int line, int column) {
        super(line, column);
    }
}

