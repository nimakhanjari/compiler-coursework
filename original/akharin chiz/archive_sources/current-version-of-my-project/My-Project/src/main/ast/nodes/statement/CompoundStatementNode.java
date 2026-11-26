package main.ast.nodes.statement;

import main.ast.nodes.BlockItemNode;
import main.visitor.ASTVisitor;
import java.util.List;

/**
 * Compound statement (block)
 */
public class CompoundStatementNode extends StatementNode {
    private List<BlockItemNode> items;

    public CompoundStatementNode(List<BlockItemNode> items) {
        this.items = items;
    }

    public List<BlockItemNode> getItems() {
        return items;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void print(int indent) {
        super.print(indent);
        if (items != null) {
            for (BlockItemNode item : items) {
                item.print(indent + 1);
            }
        }
    }
}
