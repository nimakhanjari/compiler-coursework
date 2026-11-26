package main.ast.nodes.function;

import main.ast.nodes.expression.ExpressionNode;
import main.visitor.ASTVisitor;
import java.util.List;

/**
 * Function call expression
 */
public class FunctionCallNode extends ExpressionNode {
    private ExpressionNode function;
    private List<ExpressionNode> arguments;

    public FunctionCallNode(ExpressionNode function, List<ExpressionNode> arguments) {
        this.function = function;
        this.arguments = arguments;
    }

    public ExpressionNode getFunction() {
        return function;
    }

    public List<ExpressionNode> getArguments() {
        return arguments;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void print(int indent) {
        super.print(indent);
        function.print(indent + 1);
        if (arguments != null) {
            for (ExpressionNode arg : arguments) {
                arg.print(indent + 1);
            }
        }
    }
}
