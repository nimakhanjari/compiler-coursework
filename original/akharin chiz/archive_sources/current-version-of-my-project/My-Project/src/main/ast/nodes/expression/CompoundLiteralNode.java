package main.ast.nodes.expression;

import main.ast.nodes.type.TypeNameNode;
import main.ast.nodes.declaration.InitializerListNode;
import main.visitor.ASTVisitor;

/**
 * Compound literal expression
 */
public class CompoundLiteralNode extends ExpressionNode {
    private TypeNameNode typeName;
    private InitializerListNode initializerList;

    public CompoundLiteralNode(TypeNameNode typeName, InitializerListNode initializerList) {
        this.typeName = typeName;
        this.initializerList = initializerList;
    }

    public TypeNameNode getTypeName() {
        return typeName;
    }

    public InitializerListNode getInitializerList() {
        return initializerList;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

