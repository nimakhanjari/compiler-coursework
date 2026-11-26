package main.ast.nodes.type;

import main.ast.nodes.declaration.StructDeclarationNode;
import java.util.List;

public class StructTypeNode extends TypeSpecifierNode {
    private String structOrUnion;
    private String name;
    private List<StructDeclarationNode> declarations;

    public StructTypeNode(String structOrUnion, String name, List<StructDeclarationNode> declarations) {
        this.structOrUnion = structOrUnion;
        this.name = name;
        this.declarations = declarations;
    }

    // Getters
    public String getStructOrUnion() { return structOrUnion; }
    public String getName() { return name; }
    public List<StructDeclarationNode> getDeclarations() { return declarations; }
}
