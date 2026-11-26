package main.ast.nodes.statements;

import main.visitor.IVisitor;

public abstract class JumpStatementNode extends StatementNode {
    public JumpStatementNode(int line, int column) {
        super(line, column);
    }
}
