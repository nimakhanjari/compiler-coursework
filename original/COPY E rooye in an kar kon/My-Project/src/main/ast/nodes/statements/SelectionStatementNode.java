package main.ast.nodes.statements;

import main.visitor.IVisitor;

public abstract class SelectionStatementNode extends StatementNode {
    public SelectionStatementNode(int line, int column) {
        super(line, column);
    }
}
