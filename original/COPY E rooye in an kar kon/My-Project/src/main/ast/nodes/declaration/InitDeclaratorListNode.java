package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import java.util.List;

public class InitDeclaratorListNode extends ASTNode {
    private List<InitDeclaratorNode> initDeclarators;

    public InitDeclaratorListNode(int line, int column, List<InitDeclaratorNode> initDeclarators) {
        super(line, column);
        this.initDeclarators = initDeclarators;
    }

    public List<InitDeclaratorNode> getInitDeclarators() {
        return initDeclarators;
    }

    public void setInitDeclarators(List<InitDeclaratorNode> initDeclarators) {
        this.initDeclarators = initDeclarators;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

