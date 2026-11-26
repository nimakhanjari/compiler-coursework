package main.ast.nodes.statement;

import main.ast.nodes.expression.ExpressionNode;
import main.ast.nodes.declaration.DeclarationNode;
import main.visitor.ASTVisitor;

/**
 * For statement
 */
public class ForStatementNode extends StatementNode {
    private ExpressionNode init;
    private DeclarationNode initDeclaration;
    private ExpressionNode condition;
    private ExpressionNode update;
    private StatementNode body;

    public ForStatementNode(ExpressionNode init, ExpressionNode condition,
                            ExpressionNode update, StatementNode body) {
        this.init = init;
        this.condition = condition;
        this.update = update;
        this.body = body;
    }

    public ForStatementNode(DeclarationNode initDeclaration, ExpressionNode condition,
                            ExpressionNode update, StatementNode body) {
        this.initDeclaration = initDeclaration;
        this.condition = condition;
        this.update = update;
        this.body = body;
    }

    public ExpressionNode getInit() {
        return init;
    }

    public DeclarationNode getInitDeclaration() {
        return initDeclaration;
    }

    public ExpressionNode getCondition() {
        return condition;
    }

    public ExpressionNode getUpdate() {
        return update;
    }

    public StatementNode getBody() {
        return body;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
