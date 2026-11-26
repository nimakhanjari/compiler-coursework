package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.ast.nodes.expression.ExpressionNode;
import main.visitor.ASTVisitor;

/**
 * Initializer node
 */
public class InitializerNode extends ASTNode {
    private ExpressionNode expression;
    private InitializerListNode initializerList;

    public InitializerNode(ExpressionNode expression) {
        this.expression = expression;
    }

    public InitializerNode(InitializerListNode initializerList) {
        this.initializerList = initializerList;
    }

    public ExpressionNode getExpression() {
        return expression;
    }

    public InitializerListNode getInitializerList() {
        return initializerList;
    }

    public boolean isExpression() {
        return expression != null;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void print(int indent) {
        super.print(indent);
        if (expression != null) {
            expression.print(indent + 1);
        } else if (initializerList != null) {
            initializerList.print(indent + 1);
        }
    }
}
