package main.ast.nodes.statements;

import main.visitor.IVisitor;

public class ContinueStatementNode extends JumpStatementNode {
    public ContinueStatementNode(int line, int column) {
        super(line, column);
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
