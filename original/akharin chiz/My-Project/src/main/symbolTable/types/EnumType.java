package main.symbolTable.types;

import java.util.*;

/**
 * Enum type
 */
public class EnumType extends Type {
    private String tag;
    private Map<String, Integer> constants;

    public EnumType(String tag) {
        this.tag = tag;
        this.constants = new HashMap<>();
    }

    public void addConstant(String name, int value) {
        constants.put(name, value);
    }

    public Integer getConstantValue(String name) {
        return constants.get(name);
    }

    public String getTag() {
        return tag;
    }

    public Map<String, Integer> getConstants() {
        return constants;
    }

    @Override
    public boolean isIntegral() {
        return true;
    }

    @Override
    public boolean isArithmetic() {
        return true;
    }

    @Override
    public boolean isCompatibleWith(Type other) {
        // Enums are compatible with int
        if (other instanceof PrimitiveType) {
            PrimitiveType prim = (PrimitiveType) other;
            return prim.getKind() == PrimitiveType.PrimitiveKind.INT;
        }

        if (other instanceof EnumType) {
            EnumType otherEnum = (EnumType) other;
            return tag != null && tag.equals(otherEnum.tag);
        }

        return false;
    }

    @Override
    public int getSize() {
        return 4; // Size of int
    }

    @Override
    public String toString() {
        return "enum" + (tag != null ? " " + tag : "");
    }
}
