package main.error;

/**
 * Represents a compiler error or warning
 */
public class CompilerError {
    public enum ErrorType {
        LEXICAL, SYNTAX, SEMANTIC, TYPE, WARNING
    }

    private ErrorType type;
    private String message;
    private int line;
    private int column;

    public CompilerError(ErrorType type, String message, int line, int column) {
        this.type = type;
        this.message = message;
        this.line = line;
        this.column = column;
    }

    public ErrorType getType() {
        return type;
    }

    public String getMessage() {
        return message;
    }

    public int getLine() {
        return line;
    }

    public int getColumn() {
        return column;
    }

    @Override
    public String toString() {
        String prefix = type == ErrorType.WARNING ? "warning" : "error";
        return String.format("%s:%d:%d: %s: %s",
                prefix, line, column, type.toString().toLowerCase(), message);
    }
}
