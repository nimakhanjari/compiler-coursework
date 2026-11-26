package main.ast.nodes.initializer;

import main.visitor.IVisitor;

public class ListInitializerNode extends InitializerNode {
    private InitializerListNode initializerList;

    public ListInitializerNode(int line, int column, InitializerListNode initializerList) {
        super(line, column);
        this.initializerList = initializerList;
    }

    public InitializerListNode getInitializerList() { return initializerList; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
