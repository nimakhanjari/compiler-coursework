package main.ast.nodes.expressions;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import java.util.List;

public class ArgumentExpressionListNode extends ASTNode {
    private List<ExpressionNode> expressions;

    public ArgumentExpressionListNode(int line, int column, List<ExpressionNode> expressions) {
        super(line, column);
        this.expressions = expressions;
    }

    public List<ExpressionNode> getExpressions() { return expressions; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
