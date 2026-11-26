package main.ast.nodes.initializer;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import java.util.List;

public class InitializerListNode extends ASTNode {
    private List<DesignatedInitializerNode> initializers;

    public InitializerListNode(int line, int column, List<DesignatedInitializerNode> initializers) {
        super(line, column);
        this.initializers = initializers;
    }

    public List<DesignatedInitializerNode> getInitializers() { return initializers; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
