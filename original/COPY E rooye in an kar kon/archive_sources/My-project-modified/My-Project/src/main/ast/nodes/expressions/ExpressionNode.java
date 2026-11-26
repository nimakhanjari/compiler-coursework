package main.ast.nodes.expressions;

import main.ast.nodes.ASTNode;

public abstract class ExpressionNode extends ASTNode {
    public ExpressionNode(int line, int column) {
        super(line, column);
    }
}

