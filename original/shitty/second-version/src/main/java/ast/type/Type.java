package ast.type;

import ast.ASTNode;

public abstract class Type extends ASTNode {
    public Type(int line, int column) {
        super(line, column);
    }

    public abstract String getName();
}
