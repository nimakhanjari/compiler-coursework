package main.ast.nodes.declaration;

import main.visitor.ASTVisitor;

/**
 * Member designator .member
 */
public class MemberDesignatorNode extends DesignatorNode {
    private String member;

    public MemberDesignatorNode(String member) {
        this.member = member;
    }

    public String getMember() {
        return member;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
