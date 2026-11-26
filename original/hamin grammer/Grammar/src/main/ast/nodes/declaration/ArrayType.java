package main.ast.nodes.declaration;

import main.ast.nodes.expressions.Expression;
import main.visitor.IVisitor;

public class ArrayType extends Type {
    private Type elementType;
    private Expression size; // Can be null for unspecified size

    public ArrayType(int line, int column, Type elementType, Expression size) {
        super(line, column, elementType.getTypeName());
        this.elementType = elementType;
        this.size = size;
        setConst(elementType.isConst());
        setPointerLevel(elementType.getPointerLevel());
    }

    public Type getElementType() {
        return elementType;
    }

    public Expression getSize() {
        return size;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
