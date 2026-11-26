package main.ast.nodes.type;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import main.ast.nodes.expressions.ExpressionNode;
import main.ast.nodes.declaration.ParameterListNode;

public class DirectAbstractDeclaratorNode extends ASTNode {
    public enum DeclaratorType {
        ARRAY,              // [expression?]
        FUNCTION,           // (abstractDeclarator | parameterList?)
        NESTED_ARRAY,       // directAbstractDeclarator[expression?]
        NESTED_FUNCTION     // directAbstractDeclarator(parameterList?)
    }

    private DeclaratorType type;
    private ExpressionNode arraySize; // For ARRAY and NESTED_ARRAY, optional
    private ASTNode nestedItem; // For FUNCTION: AbstractDeclaratorNode or ParameterListNode, optional
    private DirectAbstractDeclaratorNode child; // For NESTED_ARRAY and NESTED_FUNCTION

    public DirectAbstractDeclaratorNode(int line, int column, DeclaratorType type) {
        super(line, column);
        this.type = type;
    }

    // Setter methods to configure the node based on type
    public void setArraySize(ExpressionNode arraySize) { this.arraySize = arraySize; }
    public void setNestedItem(ASTNode nestedItem) { this.nestedItem = nestedItem; }
    public void setChild(DirectAbstractDeclaratorNode child) { this.child = child; }

    // Getter methods
    public DeclaratorType getType() { return type; }
    public ExpressionNode getArraySize() { return arraySize; }
    public ASTNode getNestedItem() { return nestedItem; }
    public DirectAbstractDeclaratorNode getChild() { return child; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
