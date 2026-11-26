package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import main.ast.nodes.initializer.InitializerNode;

public class InitDeclaratorNode extends ASTNode {
    private DeclaratorNode declarator;
    private InitializerNode initializer; // Optional, can be null

    public InitDeclaratorNode(int line, int column, DeclaratorNode declarator, InitializerNode initializer) {
        super(line, column);
        this.declarator = declarator;
        this.initializer = initializer;
    }

    public DeclaratorNode getDeclarator() { return declarator; }
    public InitializerNode getInitializer() { return initializer; }
    public boolean hasInitializer() { return initializer != null; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
