package main.ast.nodes.initializer;

import main.ast.nodes.ASTNode;

public abstract class DesignatorNode extends ASTNode {
    public DesignatorNode(int line, int column) {
        super(line, column);
    }
}
