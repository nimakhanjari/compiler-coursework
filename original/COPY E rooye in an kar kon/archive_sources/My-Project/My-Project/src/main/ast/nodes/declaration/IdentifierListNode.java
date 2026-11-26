package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import main.ast.nodes.expressions.IdentifierNode;
import java.util.List;

public class IdentifierListNode extends ASTNode {
    private List<IdentifierNode> identifiers;

    public IdentifierListNode(int line, int column, List<IdentifierNode> identifiers) {
        super(line, column);
        this.identifiers = identifiers;
    }

    public List<IdentifierNode> getIdentifiers() { return identifiers; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
