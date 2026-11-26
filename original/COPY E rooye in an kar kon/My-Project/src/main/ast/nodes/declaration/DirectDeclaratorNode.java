package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;

public class DirectDeclaratorNode extends ASTNode {
    private String identifier;
    private ParameterListNode parameterList;

    public DirectDeclaratorNode(int line, int column, String identifier) {
        super(line, column);
        this.identifier = identifier;
    }

    public String getIdentifier() { return identifier; }
    public void setIdentifier(String identifier) { this.identifier = identifier; }

    public ParameterListNode getParameterList() { return parameterList; }
    public void setParameterList(ParameterListNode parameterList) {
        this.parameterList = parameterList;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
