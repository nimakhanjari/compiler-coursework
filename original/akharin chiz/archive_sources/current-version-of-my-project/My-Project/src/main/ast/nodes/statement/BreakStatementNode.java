package main.ast.nodes.statement;

import main.visitor.ASTVisitor;

/**
 * Break statement
 */
public class BreakStatementNode extends StatementNode {
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
