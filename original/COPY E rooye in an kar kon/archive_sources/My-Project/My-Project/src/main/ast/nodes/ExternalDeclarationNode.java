package main.ast.nodes;

import main.visitor.IVisitor;

public class ExternalDeclarationNode extends ASTNode {
    // Base class for function definitions and declarations

    public ExternalDeclarationNode(int line, int column) {
        super(line, column);
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
