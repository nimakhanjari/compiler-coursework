package main.ast.nodes.statements;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;

public class BlockItemNode extends ASTNode {
    private ASTNode item; // StatementNode or DeclarationNode

    public BlockItemNode(int line, int column, ASTNode item) {
        super(line, column);
        this.item = item;
    }

    public ASTNode getItem() { return item; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
