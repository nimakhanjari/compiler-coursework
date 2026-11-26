package main.ast.nodes.statements;

import main.visitor.IVisitor;

public class JumpStatement extends Statement {
    public enum JumpType {
        BREAK, CONTINUE
    }

    private JumpType type;

    public JumpStatement(int line, int column, JumpType type) {
        super(line, column);
        this.type = type;
    }

    public JumpType getType() {
        return type;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
