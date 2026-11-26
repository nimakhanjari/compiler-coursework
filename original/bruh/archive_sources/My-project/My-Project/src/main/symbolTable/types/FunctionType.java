package main.symbolTable.types;

import java.util.List;

/**
 * Function type
 */
public class FunctionType extends Type {
    private Type returnType;
    private List<Type> parameterTypes;
    private boolean hasVarArgs;

    public FunctionType(Type returnType, List<Type> parameterTypes, boolean hasVarArgs) {
        this.returnType = returnType;
        this.parameterTypes = parameterTypes;
        this.hasVarArgs = hasVarArgs;
    }

    public Type getReturnType() {
        return returnType;
    }

    public List<Type> getParameterTypes() {
        return parameterTypes;
    }

    public boolean hasVarArgs() {
        return hasVarArgs;
    }

    @Override
    public boolean isFunction() {
        return true;
    }

    @Override
    public boolean isCompatibleWith(Type other) {
        if (!(other instanceof FunctionType)) {
            return false;
        }

        FunctionType otherFunc = (FunctionType) other;

        // Check return type
        if (!returnType.isCompatibleWith(otherFunc.returnType)) {
            return false;
        }

        // Check parameter count
        if (parameterTypes.size() != otherFunc.parameterTypes.size()) {
            return false;
        }

        // Check parameter types
        for (int i = 0; i < parameterTypes.size(); i++) {
            if (!parameterTypes.get(i).isCompatibleWith(otherFunc.parameterTypes.get(i))) {
                return false;
            }
        }

        return hasVarArgs == otherFunc.hasVarArgs;
    }

    @Override
    public int getSize() {
        return -1; // Functions don't have a size
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(returnType.toString()).append("(");

        for (int i = 0; i < parameterTypes.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(parameterTypes.get(i).toString());
        }

        if (hasVarArgs) {
            if (!parameterTypes.isEmpty()) sb.append(", ");
            sb.append("...");
        }

        sb.append(")");
        return sb.toString();
    }
}
