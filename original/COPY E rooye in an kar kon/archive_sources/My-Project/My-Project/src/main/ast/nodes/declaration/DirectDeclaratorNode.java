package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import main.ast.nodes.expressions.IdentifierNode;
import main.ast.nodes.expressions.ExpressionNode;

public class DirectDeclaratorNode extends ASTNode {
    public enum DeclaratorType {
        IDENTIFIER,         // Identifier
        NESTED_DECLARATOR,  // (declarator)
        ARRAY,              // directDeclarator[expression?]
        FUNCTION            // directDeclarator(parameterList | identifierList)
    }

    private DeclaratorType type;
    private IdentifierNode identifier;           // For IDENTIFIER
    private DeclaratorNode declarator;           // For NESTED_DECLARATOR
    private DirectDeclaratorNode childDeclarator; // For ARRAY and FUNCTION
    private ExpressionNode arraySize;            // For ARRAY, optional
    private ASTNode parameters;                  // For FUNCTION, ParameterListNode or IdentifierListNode

    public DirectDeclaratorNode(int line, int column, DeclaratorType type) {
        super(line, column);
        this.type = type;
    }

    // Setter methods to configure the node based on type
    public void setIdentifier(IdentifierNode identifier) { this.identifier = identifier; }
    public void setDeclarator(DeclaratorNode declarator) { this.declarator = declarator; }
    public void setChildDeclarator(DirectDeclaratorNode childDeclarator) { this.childDeclarator = childDeclarator; }
    public void setArraySize(ExpressionNode arraySize) { this.arraySize = arraySize; }
    public void setParameters(ASTNode parameters) { this.parameters = parameters; }

    // Getter methods
    public DeclaratorType getType() { return type; }
    public IdentifierNode getIdentifier() { return identifier; }
    public DeclaratorNode getDeclarator() { return declarator; }
    public DirectDeclaratorNode getChildDeclarator() { return childDeclarator; }
    public ExpressionNode getArraySize() { return arraySize; }
    public ASTNode getParameters() { return parameters; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
