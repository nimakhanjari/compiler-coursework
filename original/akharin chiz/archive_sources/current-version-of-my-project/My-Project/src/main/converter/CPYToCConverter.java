package main.converter;

import java.io.*;
import java.util.*;

/**
 * Converts CPY (Python-like indentation) syntax to C-style braces
 */
public class CPYToCConverter {
    private static final int SPACES_PER_INDENT = 4;
    private Stack<Integer> indentStack;
    private List<String> outputLines;
    private int currentLineNum;

    public CPYToCConverter() {
        this.indentStack = new Stack<>();
        this.outputLines = new ArrayList<>();
        this.currentLineNum = 0;

        // Initialize with base indent level 0
        indentStack.push(0);
    }

    /**
     * Convert CPY file to C-style syntax
     */
    public String convert(String cpyFilePath) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(cpyFilePath));
        String line;

        while ((line = reader.readLine()) != null) {
            currentLineNum++;
            processLine(line);
        }

        // Close any remaining blocks
        while (indentStack.size() > 1) {
            indentStack.pop();
            outputLines.add("}");
        }

        reader.close();

        return String.join("\n", outputLines);
    }

    private void processLine(String line) {
        // Skip empty lines and comments
        if (line.trim().isEmpty() || line.trim().startsWith("//")) {
            outputLines.add(line);
            return;
        }

        int currentIndent = getIndentLevel(line);
        String trimmedLine = line.trim();

        // Handle dedentation
        while (!indentStack.isEmpty() && currentIndent < indentStack.peek()) {
            indentStack.pop();
            outputLines.add(getIndentString(indentStack.size() - 1) + "}");
        }

        // Check for block-starting statements
        if (isBlockStart(trimmedLine)) {
            // Add the line with opening brace
            outputLines.add(getIndentString(indentStack.size() - 1) + trimmedLine + " {");

            // Push new indent level for the block
            indentStack.push(currentIndent + SPACES_PER_INDENT);
        } else if (trimmedLine.startsWith("else") || trimmedLine.startsWith("elif")) {
            // Handle else/elif special case
            outputLines.add(getIndentString(indentStack.size() - 2) + "} " + trimmedLine + " {");
        } else {
            // Regular statement
            outputLines.add(getIndentString(indentStack.size() - 1) + trimmedLine);

            // Add semicolon if needed
            addSemicolonIfNeeded();
        }
    }

    private int getIndentLevel(String line) {
        int spaces = 0;
        for (char c : line.toCharArray()) {
            if (c == ' ') {
                spaces++;
            } else if (c == '\t') {
                spaces += SPACES_PER_INDENT; // Treat tab as 4 spaces
            } else {
                break;
            }
        }
        return spaces;
    }

    private boolean isBlockStart(String line) {
        return line.endsWith(":") && (
                line.startsWith("if ") || line.startsWith("if(") ||
                        line.startsWith("else") || line.startsWith("elif") ||
                        line.startsWith("while ") || line.startsWith("while(") ||
                        line.startsWith("for ") || line.startsWith("for(") ||
                        line.startsWith("do") ||
                        line.contains("struct ") || line.contains("enum ") ||
                        line.contains("union ") ||
                        isFunctionDefinition(line)
        );
    }

    private boolean isFunctionDefinition(String line) {
        // Simple heuristic for function definitions
        line = line.trim();
        if (line.endsWith(":")) {
            line = line.substring(0, line.length() - 1).trim();
            // Check if it looks like a function signature
            return line.endsWith(")") && line.contains("(") &&
                    !line.startsWith("if") && !line.startsWith("while") &&
                    !line.startsWith("for") && !line.startsWith("switch");
        }
        return false;
    }

    private void addSemicolonIfNeeded() {
        if (outputLines.isEmpty()) return;

        String lastLine = outputLines.get(outputLines.size() - 1).trim();

        // Don't add semicolon to certain lines
        if (lastLine.endsWith(";") || lastLine.endsWith("{") ||
                lastLine.endsWith("}") || lastLine.startsWith("#") ||
                lastLine.isEmpty() || lastLine.startsWith("//")) {
            return;
        }

        // Add semicolon to statements
        outputLines.set(outputLines.size() - 1,
                outputLines.get(outputLines.size() - 1) + ";");
    }

    private String getIndentString(int level) {
        return " ".repeat(level * SPACES_PER_INDENT);
    }

    /**
     * Convert and save to file
     */
    public void convertToFile(String cpyFilePath, String outputPath) throws IOException {
        String converted = convert(cpyFilePath);

        BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath));
        writer.write(converted);
        writer.close();
    }

    /**
     * Main method for standalone usage
     */
    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Usage: java CPYToCConverter <input.cpy> [output.c]");
            System.exit(1);
        }

        String inputFile = args[0];
        String outputFile = args.length > 1 ? args[1] :
                inputFile.replaceAll("\\.cpy$", ".c");

        try {
            CPYToCConverter converter = new CPYToCConverter();
            converter.convertToFile(inputFile, outputFile);
            System.out.println("Conversion successful: " + outputFile);
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }
}
