package ast.statement;

import ast.expression.Expression;
import visitor.ASTVisitor;

public class AssignmentStatement extends Statement {
    private final String variable;
    private final Expression expression;

    public AssignmentStatement(int line, int column, String variable, Expression expression) {
        super(line, column);
        this.variable = variable;
        this.expression = expression;
    }

    public String getVariable() {
        return variable;
    }

    public Expression getExpression() {
        return expression;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
