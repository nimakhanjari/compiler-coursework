package main.ast.nodes.declaration;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;

public class Type extends ASTNode {
    public enum TypeName {
        INT, CHAR, FLOAT, DOUBLE, VOID, UNSIGNED, SIGNED,
        SHORT, LONG, BOOL, CUSTOM
    }

    private TypeName typeName;
    private String customTypeName; // Used only when typeName is CUSTOM
    private boolean isConst;
    private int pointerLevel; // 0 for non-pointer, 1 for *, 2 for **, etc.

    public Type(int line, int column, TypeName typeName) {
        super(line, column);
        this.typeName = typeName;
        this.customTypeName = null;
        this.isConst = false;
        this.pointerLevel = 0;
    }

    public Type(int line, int column, String customTypeName) {
        super(line, column);
        this.typeName = TypeName.CUSTOM;
        this.customTypeName = customTypeName;
        this.isConst = false;
        this.pointerLevel = 0;
    }

    public TypeName getTypeName() {
        return typeName;
    }

    public String getCustomTypeName() {
        return customTypeName;
    }

    public boolean isConst() {
        return isConst;
    }

    public void setConst(boolean isConst) {
        this.isConst = isConst;
    }

    public int getPointerLevel() {
        return pointerLevel;
    }

    public void setPointerLevel(int pointerLevel) {
        this.pointerLevel = pointerLevel;
    }

    public void incrementPointerLevel() {
        this.pointerLevel++;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
