package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import java.util.List;

public class InitDeclaratorListNode extends ASTNode {
    private List<InitDeclaratorNode> declarators;

    public InitDeclaratorListNode(int line, int column, List<InitDeclaratorNode> declarators) {
        super(line, column);
        this.declarators = declarators;
    }

    public List<InitDeclaratorNode> getDeclarators() { return declarators; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
