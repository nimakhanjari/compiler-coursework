package main.ast.nodes.expressions;

import main.visitor.IVisitor;
import java.util.List;

public class CommaExpressionNode extends ExpressionNode {
    private List<ExpressionNode> expressions;

    public CommaExpressionNode(int line, int column, List<ExpressionNode> expressions) {
        super(line, column);
        this.expressions = expressions;
    }

    public List<ExpressionNode> getExpressions() { return expressions; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
