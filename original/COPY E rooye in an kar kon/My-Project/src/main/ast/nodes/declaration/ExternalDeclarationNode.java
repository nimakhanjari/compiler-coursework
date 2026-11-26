package main.ast.nodes;

import main.visitor.IVisitor;
import java.util.List;

public class TranslationUnitNode extends ASTNode {
    private List<ExternalDeclarationNode> externalDeclarations;

    public TranslationUnitNode(int line, int column, List<ExternalDeclarationNode> externalDeclarations) {
        super(line, column);
        this.externalDeclarations = externalDeclarations;
    }

    public List<ExternalDeclarationNode> getExternalDeclarations() {
        return externalDeclarations;
    }

    public void setExternalDeclarations(List<ExternalDeclarationNode> externalDeclarations) {
        this.externalDeclarations = externalDeclarations;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}


