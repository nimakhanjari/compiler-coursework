package main.ast.nodes.expression;

import main.visitor.ASTVisitor;
import java.util.List;

/**
 * String literal expression
 */
public class StringLiteralNode extends ExpressionNode {
    private List<String> values; // Can be multiple for concatenation

    public StringLiteralNode(List<String> values) {
        this.values = values;
    }

    public List<String> getValues() {
        return values;
    }

    public String getConcatenatedValue() {
        StringBuilder sb = new StringBuilder();
        for (String val : values) {
            // Remove quotes and concatenate
            if (val.startsWith("\"") && val.endsWith("\"")) {
                sb.append(val.substring(1, val.length() - 1));
            }
        }
        return sb.toString();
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
        System.out.println("String: " + getConcatenatedValue());
    }
}
