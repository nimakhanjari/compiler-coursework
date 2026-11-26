package main.ast.nodes.initializer;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;

public class DesignatedInitializerNode extends ASTNode {
    private DesignationNode designation; // Optional, can be null
    private InitializerNode initializer;

    public DesignatedInitializerNode(int line, int column, DesignationNode designation, InitializerNode initializer) {
        super(line, column);
        this.designation = designation;
        this.initializer = initializer;
    }

    public DesignationNode getDesignation() { return designation; }
    public InitializerNode getInitializer() { return initializer; }
    public boolean hasDesignation() { return designation != null; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

