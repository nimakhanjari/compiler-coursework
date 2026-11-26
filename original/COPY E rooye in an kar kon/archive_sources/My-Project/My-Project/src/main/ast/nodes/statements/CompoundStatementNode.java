package main.ast.nodes.statements;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import java.util.List;

public class CompoundStatementNode extends StatementNode {
    private List<BlockItemNode> items;

    public CompoundStatementNode(int line, int column, List<BlockItemNode> items) {
        super(line, column);
        this.items = items;
    }

    public List<BlockItemNode> getItems() { return items; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
