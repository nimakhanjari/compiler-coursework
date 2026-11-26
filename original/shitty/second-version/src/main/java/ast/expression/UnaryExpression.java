package ast.expression;

import visitor.ASTVisitor;

public class UnaryExpression extends Expression {
    public enum Operator {
        INCREMENT("++"),
        DECREMENT("--");

        private final String symbol;

        Operator(String symbol) {
            this.symbol = symbol;
        }

        public String getSymbol() {
            return symbol;
        }

        public static Operator fromString(String symbol) {
            for (Operator op : Operator.values()) {
                if (op.getSymbol().equals(symbol)) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Unknown operator: " + symbol);
        }
    }

    private final Expression expression;
    private final Operator operator;

    public UnaryExpression(int line, int column, Expression expression, Operator operator) {
        super(line, column);
        this.expression = expression;
        this.operator = operator;
    }

    public Expression getExpression() {
        return expression;
    }

    public Operator getOperator() {
        return operator;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

