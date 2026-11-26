package main.ast.nodes.initializer;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import java.util.List;

public class DesignationNode extends ASTNode {
    private List<DesignatorNode> designators;

    public DesignationNode(int line, int column, List<DesignatorNode> designators) {
        super(line, column);
        this.designators = designators;
    }

    public List<DesignatorNode> getDesignators() { return designators; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
