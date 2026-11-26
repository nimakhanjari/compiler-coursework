package main.ast.nodes.statements;

import main.visitor.IVisitor;

public abstract class IterationStatementNode extends StatementNode {
    public IterationStatementNode(int line, int column) {
        super(line, column);
    }
}
