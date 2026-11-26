package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.ASTVisitor;

/**
 * Init declarator (declarator with optional initializer)
 */
public class InitDeclaratorNode extends ASTNode {
    private DeclaratorNode declarator;
    private InitializerNode initializer;

    public InitDeclaratorNode(DeclaratorNode declarator, InitializerNode initializer) {
        this.declarator = declarator;
        this.initializer = initializer;
    }

    public DeclaratorNode getDeclarator() {
        return declarator;
    }

    public InitializerNode getInitializer() {
        return initializer;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void print(int indent) {
        super.print(indent);
        declarator.print(indent + 1);
        if (initializer != null) {
            initializer.print(indent + 1);
        }
    }
}
