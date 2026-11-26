package main.ast.nodes;

import main.visitor.IVisitor;

public abstract class ASTNode {
    protected int line;
    protected int column;

    public ASTNode(int line, int column) {
        this.line = line;
        this.column = column;
    }

    public int getLine() { return line; }
    public int getColumn() { return column; }

    public abstract <T> T accept(IVisitor<T> visitor);
}


