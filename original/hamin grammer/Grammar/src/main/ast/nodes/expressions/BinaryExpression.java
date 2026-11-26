package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public class BinaryExpression extends Expression {
    public enum BinaryOperator {
        ADD("+"), SUB("-"), MUL("*"), DIV("/"), MOD("%"),
        EQ("=="), NEQ("!="), LT("<"), GT(">"), LTE("<="), GTE(">="),
        AND("&&"), OR("||"),
        BITAND("&"), BITOR("|"), BITXOR("^"),
        LSHIFT("<<"), RSHIFT(">>")
        ;

        private String symbol;

        BinaryOperator(String symbol) {
            this.symbol = symbol;
        }

        public String getSymbol() {
            return symbol;
        }
    }

    private Expression left;
    private Expression right;
    private BinaryOperator operator;

    public BinaryExpression(int line, int column,
                            Expression left, Expression right,
                            BinaryOperator operator) {
        super(line, column);
        this.left = left;
        this.right = right;
        this.operator = operator;
    }

    public Expression getLeft() {
        return left;
    }

    public Expression getRight() {
        return right;
    }

    public BinaryOperator getOperator() {
        return operator;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
