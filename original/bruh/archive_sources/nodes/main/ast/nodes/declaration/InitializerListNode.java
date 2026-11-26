package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.ASTVisitor;
import java.util.List;

/**
 * Initializer list
 */
public class InitializerListNode extends ASTNode {
    private List<DesignatedInitializerNode> initializers;

    public InitializerListNode(List<DesignatedInitializerNode> initializers) {
        this.initializers = initializers;
    }

    public List<DesignatedInitializerNode> getInitializers() {
        return initializers;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void print(int indent) {
        super.print(indent);
        for (DesignatedInitializerNode init : initializers) {
            init.print(indent + 1);
        }
    }
}
