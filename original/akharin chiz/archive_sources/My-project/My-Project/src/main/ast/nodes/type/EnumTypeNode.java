package main.ast.nodes.type;

import main.ast.nodes.declaration.EnumeratorNode;
import java.util.List;

public class EnumTypeNode extends TypeSpecifierNode {
    private String name;
    private List<EnumeratorNode> enumerators;

    public EnumTypeNode(String name, List<EnumeratorNode> enumerators) {
        this.name = name;
        this.enumerators = enumerators;
    }

    // Getters
    public String getName() { return name; }
    public List<EnumeratorNode> getEnumerators() { return enumerators; }
}
