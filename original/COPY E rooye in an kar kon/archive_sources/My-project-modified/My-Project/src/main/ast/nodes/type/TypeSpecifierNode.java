package main.ast.nodes.type;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;

public class TypeSpecifierNode extends ASTNode {
    private String type; // void, char, int, etc.

    public TypeSpecifierNode(int line, int column, String type) {
        super(line, column);
        this.type = type;
    }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

