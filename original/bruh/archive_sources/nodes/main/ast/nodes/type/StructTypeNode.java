package main.ast.nodes.type;

import main.ast.nodes.declaration.DeclarationNode;
import main.visitor.ASTVisitor;
import java.util.List;

/**
 * Struct/Union type node
 */
public class StructTypeNode extends TypeNode {
    private boolean isUnion;
    private String tag;
    private List<DeclarationNode> members;

    public StructTypeNode(boolean isUnion, String tag, List<DeclarationNode> members) {
        this.isUnion = isUnion;
        this.tag = tag;
        this.members = members;
    }

    public boolean isUnion() {
        return isUnion;
    }

    public String getTag() {
        return tag;
    }

    public List<DeclarationNode> getMembers() {
        return members;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
