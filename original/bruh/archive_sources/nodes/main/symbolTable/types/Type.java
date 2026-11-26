package main.symbolTable.types;

/**
 * Base class for all types
 */
public abstract class Type {
    public abstract boolean isCompatibleWith(Type other);
    public abstract int getSize();
    public abstract String toString();

    public boolean isArithmetic() {
        return false;
    }

    public boolean isIntegral() {
        return false;
    }

    public boolean isPointer() {
        return false;
    }

    public boolean isArray() {
        return false;
    }

    public boolean isFunction() {
        return false;
    }

    public boolean isStruct() {
        return false;
    }

    public boolean isVoid() {
        return false;
    }

    public boolean isComplete() {
        return true;
    }
}
