package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;

public class PointerNode extends ASTNode {
    private int stars; // number of * symbols

    public PointerNode(int line, int column, int stars) {
        super(line, column);
        this.stars = stars;
    }

    public int getStars() { return stars; }
    public void setStars(int stars) { this.stars = stars; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
