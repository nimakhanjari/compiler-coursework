package main.ast.nodes.initializer;

import main.ast.nodes.ASTNode;

public abstract class InitializerNode extends ASTNode {
    public InitializerNode(int line, int column) {
        super(line, column);
    }
}
