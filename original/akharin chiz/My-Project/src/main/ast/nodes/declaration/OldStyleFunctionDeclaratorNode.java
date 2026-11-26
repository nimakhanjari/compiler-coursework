package main.ast.nodes.declaration;

import main.visitor.ASTVisitor;
import java.util.List;

/**
 * Old-style function declarator (K&R style)
 */
public class OldStyleFunctionDeclaratorNode extends DirectDeclaratorNode {
    private DirectDeclaratorNode declarator;
    private List<String> identifiers;

    public OldStyleFunctionDeclaratorNode(DirectDeclaratorNode declarator,
                                          List<String> identifiers) {
        this.declarator = declarator;
        this.identifiers = identifiers;
    }

    public DirectDeclaratorNode getDeclarator() {
        return declarator;
    }

    public List<String> getIdentifiers() {
        return identifiers;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
