// 📁 مسیر: src/main/ast/nodes/statements/ThrowStatement.java
package main.ast.nodes.statements;

import main.ast.nodes.expression.Expression;
import main.visitor.IVisitor;

public class ThrowStatement extends Statement {
    private Expression exception;

    public ThrowStatement(Expression exception) {
        this.exception = exception;
    }

    public Expression getException() {
        return exception;
    }

    @Override
    public String toString() {
        return "Throw(" + exception + ")";
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
} 