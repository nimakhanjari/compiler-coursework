package main.ast.nodes.type;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import main.ast.nodes.declaration.TypeSpecifierNode;
import main.ast.nodes.declaration.ConstNode;
import java.util.List;

public class SpecifierQualifierListNode extends ASTNode {
    private List<ASTNode> specifiersAndQualifiers; // Can be TypeSpecifierNode or ConstNode

    public SpecifierQualifierListNode(int line, int column, List<ASTNode> specifiersAndQualifiers) {
        super(line, column);
        this.specifiersAndQualifiers = specifiersAndQualifiers;
    }

    public List<ASTNode> getSpecifiersAndQualifiers() { return specifiersAndQualifiers; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

