package main.ast.nodes.statements;

import main.visitor.IVisitor;

public class BreakStatementNode extends JumpStatementNode {
    public BreakStatementNode(int line, int column) {
        super(line, column);
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
