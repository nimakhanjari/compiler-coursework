package main.ast.nodes.expression.binary;

import main.ast.nodes.expression.ExpressionNode;
import main.visitor.ASTVisitor;

/**
 * Member access expression (. or ->)
 */
public class MemberAccessNode extends ExpressionNode {
    private ExpressionNode object;
    private String member;
    private boolean isArrow; // true for ->, false for .

    public MemberAccessNode(ExpressionNode object, String member, boolean isArrow) {
        this.object = object;
        this.member = member;
        this.isArrow = isArrow;
        setLvalue(true); // Member access can be lvalue
    }

    public ExpressionNode getObject() {
        return object;
    }

    public String getMember() {
        return member;
    }

    public boolean isArrow() {
        return isArrow;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
