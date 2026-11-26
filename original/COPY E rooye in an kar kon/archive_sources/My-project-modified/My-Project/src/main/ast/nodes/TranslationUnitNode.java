package main.ast.nodes;

import main.ast.nodes.declaration.ExternalDeclarationNode;
import main.visitor.IVisitor;
import java.util.List;

public class TranslationUnitNode extends ASTNode {
    private List<ExternalDeclarationNode> declarations;

    public TranslationUnitNode(int line, int column, List<ExternalDeclarationNode> declarations) {
        super(line, column);
        this.declarations = declarations;
    }

    public List<ExternalDeclarationNode> getDeclarations() { return declarations; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
