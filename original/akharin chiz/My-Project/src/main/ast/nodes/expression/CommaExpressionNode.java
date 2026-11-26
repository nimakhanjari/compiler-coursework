package main.ast.nodes.expression;

import java.util.List;

public class CommaExpressionNode extends ExpressionNode {
    private List<ExpressionNode> expressions;

    public CommaExpressionNode(List<ExpressionNode> expressions) {
        this.expressions = expressions;
    }

    // Getter
    public List<ExpressionNode> getExpressions() { return expressions; }
}
