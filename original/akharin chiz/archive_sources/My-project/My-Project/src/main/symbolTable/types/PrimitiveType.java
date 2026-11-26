package main.symbolTable.types;

/**
 * Primitive types
 */
public class PrimitiveType extends Type {
    public enum PrimitiveKind {
        VOID(0, false, false),
        CHAR(1, true, true),
        SIGNED_CHAR(1, true, true),
        UNSIGNED_CHAR(1, true, true),
        SHORT(2, true, true),
        UNSIGNED_SHORT(2, true, true),
        INT(4, true, true),
        UNSIGNED_INT(4, true, true),
        LONG(8, true, true),
        UNSIGNED_LONG(8, true, true),
        LONG_LONG(8, true, true),
        UNSIGNED_LONG_LONG(8, true, true),
        FLOAT(4, true, false),
        DOUBLE(8, true, false),
        LONG_DOUBLE(16, true, false),
        BOOL(1, true, true);

        private final int size;
        private final boolean arithmetic;
        private final boolean integral;

        PrimitiveKind(int size, boolean arithmetic, boolean integral) {
            this.size = size;
            this.arithmetic = arithmetic;
            this.integral = integral;
        }
    }

    private PrimitiveKind kind;

    public PrimitiveType(PrimitiveKind kind) {
        this.kind = kind;
    }

    public PrimitiveKind getKind() {
        return kind;
    }

    @Override
    public boolean isArithmetic() {
        return kind.arithmetic;
    }

    @Override
    public boolean isIntegral() {
        return kind.integral;
    }

    @Override
    public boolean isVoid() {
        return kind == PrimitiveKind.VOID;
    }

    @Override
    public boolean isCompatibleWith(Type other) {
        if (!(other instanceof PrimitiveType)) {
            return false;
        }

        PrimitiveType otherPrim = (PrimitiveType) other;

        // Same type
        if (kind == otherPrim.kind) {
            return true;
        }

        // Arithmetic types are compatible
        return isArithmetic() && otherPrim.isArithmetic();
    }

    @Override
    public int getSize() {
        return kind.size;
    }

    @Override
    public String toString() {
        return kind.name().toLowerCase().replace('_', ' ');
    }
}
