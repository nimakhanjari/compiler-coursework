package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import java.util.List;

public class DeclarationSpecifiersNode extends ASTNode {
    private List<DeclarationSpecifierNode> specifiers;

    public DeclarationSpecifiersNode(int line, int column, List<DeclarationSpecifierNode> specifiers) {
        super(line, column);
        this.specifiers = specifiers;
    }

    public List<DeclarationSpecifierNode> getSpecifiers() { return specifiers; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
