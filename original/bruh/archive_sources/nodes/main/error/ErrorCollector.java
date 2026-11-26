package main.error;

import java.util.*;

/**
 * Collects and manages compiler errors
 */
public class ErrorCollector {
    private List<CompilerError> errors;
    private List<CompilerError> warnings;

    public ErrorCollector() {
        this.errors = new ArrayList<>();
        this.warnings = new ArrayList<>();
    }

    public void addError(CompilerError error) {
        errors.add(error);
    }

    public void addWarning(CompilerError warning) {
        warnings.add(warning);
    }

    public boolean hasErrors() {
        return !errors.isEmpty();
    }

    public boolean hasWarnings() {
        return !warnings.isEmpty();
    }

    public List<CompilerError> getErrors() {
        return errors;
    }

    public List<CompilerError> getWarnings() {
        return warnings;
    }

    public void printErrors() {
        // Sort errors by line number
        errors.sort(Comparator.comparingInt(CompilerError::getLine));

        for (CompilerError error : errors) {
            System.err.println(error);
        }

        if (!errors.isEmpty()) {
            System.err.println(errors.size() + " error(s) generated.");
        }
    }

    public void printWarnings() {
        warnings.sort(Comparator.comparingInt(CompilerError::getLine));

        for (CompilerError warning : warnings) {
            System.err.println(warning);
        }

        if (!warnings.isEmpty()) {
            System.err.println(warnings.size() + " warning(s) generated.");
        }
    }
}
