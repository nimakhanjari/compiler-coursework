package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import java.util.List;

public class DeclarationListNode extends ASTNode {
    private List<DeclarationNode> declarations;

    public DeclarationListNode(int line, int column, List<DeclarationNode> declarations) {
        super(line, column);
        this.declarations = declarations;
    }

    public List<DeclarationNode> getDeclarations() { return declarations; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
