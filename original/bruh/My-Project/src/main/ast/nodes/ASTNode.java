package main.ast.nodes;

import main.visitor.ASTVisitor;

/**
 * Base class for all AST nodes
 */
public abstract class ASTNode {
    private int line;
    private int column;

    public int getLine() {
        return line;
    }

    public void setLine(int line) {
        this.line = line;
    }

    public int getColumn() {
        return column;
    }

    public void setColumn(int column) {
        this.column = column;
    }

    /**
     * Accept method for visitor pattern
     */
    public abstract <T> T accept(ASTVisitor<T> visitor);

    /**
     * Print the AST node with indentation
     */
    public void print(int indent) {
        for (int i = 0; i < indent; i++) {
            System.out.print("  ");
        }
        System.out.println(this.getClass().getSimpleName());
    }
}
