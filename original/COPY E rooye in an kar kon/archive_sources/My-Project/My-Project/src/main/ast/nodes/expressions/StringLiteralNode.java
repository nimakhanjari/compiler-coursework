package main.ast.nodes.expressions;

import main.visitor.IVisitor;
import java.util.List;

public class StringLiteralNode extends ExpressionNode {
    private List<String> strings; // For string literal concatenation

    public StringLiteralNode(int line, int column, List<String> strings) {
        super(line, column);
        this.strings = strings;
    }

    public List<String> getStrings() { return strings; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
