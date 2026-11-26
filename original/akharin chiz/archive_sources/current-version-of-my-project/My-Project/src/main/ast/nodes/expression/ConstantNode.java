package main.ast.nodes.expression;

import main.visitor.ASTVisitor;

/**
 * Constant expression
 */
public class ConstantNode extends ExpressionNode {
    public enum ConstantType {
        INTEGER, FLOAT, CHARACTER
    }

    private String value;
    private ConstantType constantType;

    public ConstantNode(String value, ConstantType constantType) {
        this.value = value;
        this.constantType = constantType;
    }

    public String getValue() {
        return value;
    }

    public ConstantType getConstantType() {
        return constantType;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void print(int indent) {
        super.print(indent);
        for (int i = 0; i <= indent; i++) {
            System.out.print("  ");
        }
        System.out.println("Constant: " + value + " (" + constantType + ")");
    }
}
