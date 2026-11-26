package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import java.util.List;

public class ParameterListNode extends ASTNode {
    private List<ParameterDeclarationNode> parameters;

    public ParameterListNode(int line, int column, List<ParameterDeclarationNode> parameters) {
        super(line, column);
        this.parameters = parameters;
    }

    public List<ParameterDeclarationNode> getParameters() { return parameters; }
    public void setParameters(List<ParameterDeclarationNode> parameters) {
        this.parameters = parameters;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}


