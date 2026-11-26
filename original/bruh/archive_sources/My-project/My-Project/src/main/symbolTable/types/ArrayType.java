package main.symbolTable.types;

/**
 * Array type
 */
public class ArrayType extends Type {
    private Type elementType;
    private int size; // -1 for unsized arrays

    public ArrayType(Type elementType, int size) {
        this.elementType = elementType;
        this.size = size;
    }

    public Type getElementType() {
        return elementType;
    }

    public int getArraySize() {
        return size;
    }

    @Override
    public boolean isArray() {
        return true;
    }

    @Override
    public boolean isComplete() {
        return size >= 0;
    }

    @Override
    public boolean isCompatibleWith(Type other) {
        if (!(other instanceof ArrayType)) {
            return false;
        }

        ArrayType otherArray = (ArrayType) other;
        return elementType.isCompatibleWith(otherArray.elementType);
    }

    @Override
    public int getSize() {
        if (size < 0) {
            return -1; // Incomplete type
        }
        return size * elementType.getSize();
    }

    @Override
    public String toString() {
        if (size >= 0) {
            return elementType.toString() + "[" + size + "]";
        } else {
            return elementType.toString() + "[]";
        }
    }
}
