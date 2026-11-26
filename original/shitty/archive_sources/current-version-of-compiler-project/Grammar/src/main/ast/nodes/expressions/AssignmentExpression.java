package main.ast.nodes.expressions;

import main.visitor.IVisitor;

public class AssignmentExpression extends Expression {
    public enum AssignmentOperator {
        ASSIGN("="), ADD_ASSIGN("+="), SUB_ASSIGN("-="),
        MUL_ASSIGN("*="), DIV_ASSIGN("/="), MOD_ASSIGN("%="),
        BIT_AND_ASSIGN("&="), BIT_OR_ASSIGN("|="), BIT_XOR_ASSIGN("^="),
        LSHIFT_ASSIGN("<<="), RSHIFT_ASSIGN(">>=")
        ;

        private String symbol;

        AssignmentOperator(String symbol) {
            this.symbol = symbol;
        }

        public String getSymbol() {
            return symbol;
        }
    }

    private Expression lhs;
    private Expression rhs;
    private AssignmentOperator operator;

    public AssignmentExpression(int line, int column,
                                Expression lhs, Expression rhs,
                                AssignmentOperator operator) {
        super(line, column);
        this.lhs = lhs;
        this.rhs = rhs;
        this.operator = operator;
    }

    public Expression getLhs() {
        return lhs;
    }

    public Expression getRhs() {
        return rhs;
    }

    public AssignmentOperator getOperator() {
        return operator;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
