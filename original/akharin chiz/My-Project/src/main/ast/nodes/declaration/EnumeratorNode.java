package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.ast.nodes.expression.ExpressionNode;

public class EnumeratorNode extends ASTNode {
    private String name;
    private ExpressionNode value;

    public EnumeratorNode(String name, ExpressionNode value) {
        this.name = name;
        this.value = value;
    }

    // Getters
    public String getName() { return name; }
    public ExpressionNode getValue() { return value; }
}
