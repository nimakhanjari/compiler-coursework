package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public class FunctionCallNode extends ExpressionNode {
    private ExpressionNode function;
    private ArgumentExpressionListNode arguments; // Optional, can be null

    public FunctionCallNode(int line, int column, ExpressionNode function, ArgumentExpressionListNode arguments) {
        super(line, column);
        this.function = function;
        this.arguments = arguments;
    }

    public ExpressionNode getFunction() { return function; }
    public ArgumentExpressionListNode getArguments() { return arguments; }
    public boolean hasArguments() { return arguments != null; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
