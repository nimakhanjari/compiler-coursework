package main.semantics;

import main.ast.nodes.expression.binary.BinaryExpressionNode;
import main.ast.nodes.expression.unary.UnaryExpressionNode;
import main.symbolTable.SymbolTable;
import main.symbolTable.types.*;

/**
 * Type checking utilities
 */
public class TypeChecker {
    private SymbolTable symbolTable;

    public TypeChecker(SymbolTable symbolTable) {
        this.symbolTable = symbolTable;
    }

    public boolean areTypesCompatible(Type t1, Type t2) {
        if (t1 == null || t2 == null) {
            return false;
        }

        // Same type
        if (t1.equals(t2)) {
            return true;
        }

        // Check compatibility
        return t1.isCompatibleWith(t2);
    }

    public Type checkBinaryOperation(Type leftType, Type rightType,
                                     BinaryExpressionNode.BinaryOperator op) {
        switch (op) {
            case ADD:
            case SUB:
                // Arithmetic or pointer arithmetic
                if (leftType.isArithmetic() && rightType.isArithmetic()) {
                    return promoteArithmetic(leftType, rightType);
                } else if (leftType.isPointer() && rightType.isIntegral()) {
                    return leftType;
                } else if (leftType.isIntegral() && rightType.isPointer()) {
                    return rightType;
                } else if (op == BinaryExpressionNode.BinaryOperator.SUB &&
                        leftType.isPointer() && rightType.isPointer()) {
                    // Pointer difference
                    return new PrimitiveType(PrimitiveType.PrimitiveKind.LONG);
                }
                break;

            case MUL:
            case DIV:
            case MOD:
                if (leftType.isArithmetic() && rightType.isArithmetic()) {
                    return promoteArithmetic(leftType, rightType);
                }
                break;

            case LT:
            case GT:
            case LE:
            case GE:
            case EQ:
            case NE:
                if ((leftType.isArithmetic() && rightType.isArithmetic()) ||
                        (leftType.isPointer() && rightType.isPointer())) {
                    return new PrimitiveType(PrimitiveType.PrimitiveKind.INT);
                }
                break;

            case BITWISE_AND:
            case BITWISE_OR:
            case BITWISE_XOR:
            case SHIFT_LEFT:
            case SHIFT_RIGHT:
                if (leftType.isIntegral() && rightType.isIntegral()) {
                    return promoteArithmetic(leftType, rightType);
                }
                break;

            case LOGICAL_AND:
            case LOGICAL_OR:
                if ((leftType.isArithmetic() || leftType.isPointer()) &&
                        (rightType.isArithmetic() || rightType.isPointer())) {
                    return new PrimitiveType(PrimitiveType.PrimitiveKind.INT);
                }
                break;

            case ARRAY_ACCESS:
                if (leftType.isArray()) {
                    ArrayType arrayType = (ArrayType) leftType;
                    return arrayType.getElementType();
                } else if (leftType.isPointer()) {
                    PointerType ptrType = (PointerType) leftType;
                    return ptrType.getPointeeType();
                }
                break;

            case MEMBER_ACCESS:
            case PTR_MEMBER_ACCESS:
                // Handled specially
                break;
        }

        return null;
    }

    public Type checkUnaryOperation(Type operandType, UnaryExpressionNode.UnaryOperator op) {
        switch (op) {
            case PLUS:
            case MINUS:
                if (operandType.isArithmetic()) {
                    return promoteUnary(operandType);
                }
                break;

            case NOT:
                if (operandType.isArithmetic() || operandType.isPointer()) {
                    return new PrimitiveType(PrimitiveType.PrimitiveKind.INT);
                }
                break;

            case BITWISE_NOT:
                if (operandType.isIntegral()) {
                    return promoteUnary(operandType);
                }
                break;

            case ADDRESS_OF:
                return new PointerType(operandType);

            case DEREFERENCE:
                if (operandType.isPointer()) {
                    PointerType ptrType = (PointerType) operandType;
                    return ptrType.getPointeeType();
                } else if (operandType.isArray()) {
                    ArrayType arrayType = (ArrayType) operandType;
                    return arrayType.getElementType();
                }
                break;
        }

        return null;
    }

    private Type promoteArithmetic(Type t1, Type t2) {
        // Simplified arithmetic promotion
        if (t1 instanceof PrimitiveType && t2 instanceof PrimitiveType) {
            PrimitiveType p1 = (PrimitiveType) t1;
            PrimitiveType p2 = (PrimitiveType) t2;

            // If either is double, result is double
            if (p1.getKind() == PrimitiveType.PrimitiveKind.DOUBLE ||
                    p2.getKind() == PrimitiveType.PrimitiveKind.DOUBLE) {
                return new PrimitiveType(PrimitiveType.PrimitiveKind.DOUBLE);
            }

            // If either is float, result is float
            if (p1.getKind() == PrimitiveType.PrimitiveKind.FLOAT ||
                    p2.getKind() == PrimitiveType.PrimitiveKind.FLOAT) {
                return new PrimitiveType(PrimitiveType.PrimitiveKind.FLOAT);
            }

            // If either is long, result is long
            if (p1.getKind() == PrimitiveType.PrimitiveKind.LONG ||
                    p2.getKind() == PrimitiveType.PrimitiveKind.LONG) {
                return new PrimitiveType(PrimitiveType.PrimitiveKind.LONG);
            }

            // Otherwise int
            return new PrimitiveType(PrimitiveType.PrimitiveKind.INT);
        }

        return t1;
    }

    private Type promoteUnary(Type type) {
        if (type instanceof PrimitiveType) {
            PrimitiveType prim = (PrimitiveType) type;

            // Char and short are promoted to int
            if (prim.getKind() == PrimitiveType.PrimitiveKind.CHAR ||
                    prim.getKind() == PrimitiveType.PrimitiveKind.SHORT) {
                return new PrimitiveType(PrimitiveType.PrimitiveKind.INT);
            }
        }

        return type;
    }
}
