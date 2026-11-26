package main.symbolTable;

import main.symbolTable.types.Type;

/**
 * Symbol in the symbol table
 */
public class Symbol {
    public enum SymbolKind {
        VARIABLE, FUNCTION, TYPE, PARAMETER, LABEL, ENUM_CONSTANT
    }

    private String name;
    private Type type;
    private SymbolKind kind;
    private int line;
    private int column;
    private boolean isDefined;
    private Object value; // For constants

    public Symbol(String name, Type type, SymbolKind kind) {
        this.name = name;
        this.type = type;
        this.kind = kind;
        this.isDefined = false;
    }

    public String getName() {
        return name;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public SymbolKind getKind() {
        return kind;
    }

    public int getLine() {
        return line;
    }

    public void setLine(int line) {
        this.line = line;
    }

    public int getColumn() {
        return column;
    }

    public void setColumn(int column) {
        this.column = column;
    }

    public boolean isDefined() {
        return isDefined;
    }

    public void setDefined(boolean defined) {
        isDefined = defined;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return String.format("%s: %s %s", name, kind, type);
    }
}
