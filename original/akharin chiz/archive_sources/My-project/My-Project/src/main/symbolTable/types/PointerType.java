package main.symbolTable.types;

/**
 * Pointer type
 */
public class PointerType extends Type {
    private Type pointeeType;

    public PointerType(Type pointeeType) {
        this.pointeeType = pointeeType;
    }

    public Type getPointeeType() {
        return pointeeType;
    }

    @Override
    public boolean isPointer() {
        return true;
    }

    @Override
    public boolean isCompatibleWith(Type other) {
        if (!(other instanceof PointerType)) {
            return false;
        }

        PointerType otherPtr = (PointerType) other;

        // void* is compatible with any pointer
        if (pointeeType.isVoid() || otherPtr.pointeeType.isVoid()) {
            return true;
        }

        return pointeeType.isCompatibleWith(otherPtr.pointeeType);
    }

    @Override
    public int getSize() {
        return 8; // 64-bit pointers
    }

    @Override
    public String toString() {
        return pointeeType.toString() + "*";
    }
}
