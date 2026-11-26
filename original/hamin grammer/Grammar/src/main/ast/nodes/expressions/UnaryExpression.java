package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public class UnaryExpression extends Expression {
    public enum UnaryOperator {
        PLUS("+"), MINUS("-"), NOT("!"), BIT_NOT("~"),
        PRE_INC("++"), PRE_DEC("--"), POST_INC("++"), POST_DEC("--")
        ;

        private String symbol;

        UnaryOperator(String symbol) {
            this.symbol = symbol;
        }

        public String getSymbol() {
            return symbol;
        }
    }

    private Expression operand;
    private UnaryOperator operator;
    private boolean isPrefix; // True for prefix operators, false for postfix

    public UnaryExpression(int line, int column,
                           Expression operand, UnaryOperator operator,
                           boolean isPrefix) {
        super(line, column);
        this.operand = operand;
        this.operator = operator;
        this.isPrefix = isPrefix;
    }

    public Expression getOperand() {
        return operand;
    }

    public UnaryOperator getOperator() {
        return operator;
    }

    public boolean isPrefix() {
        return isPrefix;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

