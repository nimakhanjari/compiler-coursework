package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import java.util.List;

public class PointerNode extends ASTNode {
    private boolean isConst;
    private int pointerLevel; // Number of '*'

    public PointerNode(int line, int column, boolean isConst, int pointerLevel) {
        super(line, column);
        this.isConst = isConst;
        this.pointerLevel = pointerLevel;
    }

    public boolean isConst() { return isConst; }
    public int getPointerLevel() { return pointerLevel; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
