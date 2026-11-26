package main.ast.nodes.expression;

import main.ast.nodes.declaration.InitializerNode;
import java.util.List;

public class InitializerListNode extends InitializerNode {
    private List<InitializerNode> initializers;

    public InitializerListNode(List<InitializerNode> initializers) {
        this.initializers = initializers;
    }

    // Getter
    public List<InitializerNode> getInitializers() { return initializers; }
}
