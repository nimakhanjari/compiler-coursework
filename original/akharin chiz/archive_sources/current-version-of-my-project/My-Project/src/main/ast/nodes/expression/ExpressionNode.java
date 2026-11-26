package main.ast.nodes.expression;

import main.ast.nodes.ASTNode;
import main.symbolTable.types.Type;

/**
 * Abstract base for all expressions
 */
public abstract class ExpressionNode extends ASTNode {
    private Type type;
    private boolean lvalue = false;

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public boolean isLvalue() {
        return lvalue;
    }

    public void setLvalue(boolean lvalue) {
        this.lvalue = lvalue;
    }
}
