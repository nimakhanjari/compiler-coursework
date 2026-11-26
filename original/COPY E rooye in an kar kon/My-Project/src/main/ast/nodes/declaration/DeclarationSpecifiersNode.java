package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.ast.nodes.type.TypeSpecifierNode;
import main.visitor.IVisitor;
import java.util.List;

public class DeclarationSpecifiersNode extends ASTNode {
    private List<String> storageClassSpecifiers;
    private List<TypeSpecifierNode> typeSpecifiers;
    private List<String> typeQualifiers;

    public DeclarationSpecifiersNode(int line, int column) {
        super(line, column);
    }

    public List<String> getStorageClassSpecifiers() {
        return storageClassSpecifiers;
    }

    public void setStorageClassSpecifiers(List<String> storageClassSpecifiers) {
        this.storageClassSpecifiers = storageClassSpecifiers;
    }

    public List<TypeSpecifierNode> getTypeSpecifiers() {
        return typeSpecifiers;
    }

    public void setTypeSpecifiers(List<TypeSpecifierNode> typeSpecifiers) {
        this.typeSpecifiers = typeSpecifiers;
    }

    public List<String> getTypeQualifiers() {
        return typeQualifiers;
    }

    public void setTypeQualifiers(List<String> typeQualifiers) {
        this.typeQualifiers = typeQualifiers;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
