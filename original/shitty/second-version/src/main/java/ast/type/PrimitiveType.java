package ast.type;

import visitor.ASTVisitor;

public class PrimitiveType extends Type {
    public enum TypeKind {
        INT("int"),
        DOUBLE("double"),
        STRING("string"),
        BOOL("bool");

        private final String name;

        TypeKind(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public static TypeKind fromString(String name) {
            for (TypeKind kind : TypeKind.values()) {
                if (kind.getName().equals(name)) {
                    return kind;
                }
            }
            throw new IllegalArgumentException("Unknown type: " + name);
        }
    }

    private final TypeKind kind;

    public PrimitiveType(int line, int column, TypeKind kind) {
        super(line, column);
        this.kind = kind;
    }

    public TypeKind getKind() {
        return kind;
    }

    @Override
    public String getName() {
        return kind.getName();
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

