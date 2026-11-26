package main.ast.nodes.statement;

import main.visitor.ASTVisitor;

/**
 * Continue statement
 */
public class ContinueStatementNode extends StatementNode {
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
