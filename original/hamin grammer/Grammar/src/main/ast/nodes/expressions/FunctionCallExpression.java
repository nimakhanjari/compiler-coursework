package main.ast.nodes.expressions;

import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class FunctionCallExpression extends Expression {
    private Expression function; // Usually an IdentifierExpression
    private List<Expression> arguments;

    public FunctionCallExpression(int line, int column, Expression function) {
        super(line, column);
        this.function = function;
        this.arguments = new ArrayList<>();
    }

    public Expression getFunction() {
        return function;
    }

    public List<Expression> getArguments() {
        return arguments;
    }

    public void addArgument(Expression argument) {
        this.arguments.add(argument);
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
