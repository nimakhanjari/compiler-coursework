package ast;

import visitor.ASTVisitor;

public abstract class ASTNode {
    private final int line;
    private final int column;

    public ASTNode(int line, int column) {
        this.line = line;
        this.column = column;
    }

    public int getLine() {
        return line;
    }

    public int getColumn() {
        return column;
    }

    // Visitor pattern support
    public abstract <T> T accept(ASTVisitor<T> visitor);
}

