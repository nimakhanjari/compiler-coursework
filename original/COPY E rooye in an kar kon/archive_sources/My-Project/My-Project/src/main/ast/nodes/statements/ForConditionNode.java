package main.ast.nodes.statements;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import main.ast.nodes.expressions.ExpressionNode;

public class ForConditionNode extends ASTNode {
    private ASTNode initialization; // Can be ForDeclarationNode or ExpressionNode or null
    private ForExpressionNode condition; // Optional, can be null
    private ForExpressionNode iteration; // Optional, can be null

    public ForConditionNode(int line, int column,
                            ASTNode initialization,
                            ForExpressionNode condition,
                            ForExpressionNode iteration) {
        super(line, column);
        this.initialization = initialization;
        this.condition = condition;
        this.iteration = iteration;
    }

    public ASTNode getInitialization() { return initialization; }
    public ForExpressionNode getCondition() { return condition; }
    public ForExpressionNode getIteration() { return iteration; }
    public boolean hasInitialization() { return initialization != null; }
    public boolean hasCondition() { return condition != null; }
    public boolean hasIteration() { return iteration != null; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
