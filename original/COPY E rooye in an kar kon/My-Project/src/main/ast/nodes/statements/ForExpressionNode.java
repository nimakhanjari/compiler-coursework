package main.ast.nodes.statements;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import main.ast.nodes.expressions.ExpressionNode;
import java.util.List;

public class ForExpressionNode extends ASTNode {
    private List<ExpressionNode> expressions;

    public ForExpressionNode(int line, int column, List<ExpressionNode> expressions) {
        super(line, column);
        this.expressions = expressions;
    }

    public List<ExpressionNode> getExpressions() { return expressions; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

