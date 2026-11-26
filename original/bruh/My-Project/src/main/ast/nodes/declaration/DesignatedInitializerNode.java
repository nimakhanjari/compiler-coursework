package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.ASTVisitor;
import java.util.List;

/**
 * Designated initializer
 */
public class DesignatedInitializerNode extends ASTNode {
    private List<DesignatorNode> designators;
    private InitializerNode initializer;

    public DesignatedInitializerNode(List<DesignatorNode> designators,
                                     InitializerNode initializer) {
        this.designators = designators;
        this.initializer = initializer;
    }

    public List<DesignatorNode> getDesignators() {
        return designators;
    }

    public InitializerNode getInitializer() {
        return initializer;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
