package main;

import main.ast.nodes.ProgramNode;
import main.grammar.SimpleLangLexer;
import main.grammar.SimpleLangParser;
import main.visitor.ASTBuilder;
import main.semantics.SemanticAnalyzer;
import main.codegen.CodeGenerator;
import main.error.ErrorCollector;
import main.converter.CPYToCConverter;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.io.*;
import java.nio.file.*;

/**
 * Main compiler driver with CPY support
 */
public class SimpleLangCompiler {
    private boolean debugMode = false;
    private boolean printAST = false;
    private boolean printSymbolTable = false;
    private boolean keepIntermediateFiles = false;

    public static void main(String[] args) {
        SimpleLangCompiler compiler = new SimpleLangCompiler();
        compiler.compile(args);
    }

    public void compile(String[] args) {
        if (args.length == 0) {
            System.err.println("Usage: java SimpleLangCompiler <input-file> [options]");
            System.err.println("Input file can be .cpy or .c");
            System.err.println("Options:");
            System.err.println("  --debug          Enable debug mode");
            System.err.println("  --ast            Print AST");
            System.err.println("  --symbols        Print symbol table");
            System.err.println("  --keep-temp      Keep intermediate C files");
            System.exit(1);
        }

        String inputFile = args[0];

        // Parse options
        for (int i = 1; i < args.length; i++) {
            switch (args[i]) {
                case "--debug":
                    debugMode = true;
                    break;
                case "--ast":
                    printAST = true;
                    break;
                case "--symbols":
                    printSymbolTable = true;
                    break;
                case "--keep-temp":
                    keepIntermediateFiles = true;
                    break;
            }
        }

        try {
            String sourceFile = inputFile;
            boolean isCPYFile = inputFile.endsWith(".cpy");
            String tempCFile = null;

            // Step 1: CPY to C conversion if needed
            if (isCPYFile) {
                System.out.println("Converting CPY to C...");
                CPYToCConverter cpyConverter = new CPYToCConverter();

                // Create temp C file
                tempCFile = inputFile.replaceAll("\\.cpy$", "_temp.c");
                cpyConverter.convertToFile(inputFile, tempCFile);
                sourceFile = tempCFile;

                if (debugMode) {
                    System.out.println("CPY conversion completed: " + tempCFile);
                }
            }

            // Step 2: Compile C code
            System.out.println("Compiling " + sourceFile + "...");

            // Create input stream
            FileInputStream inputStream = new FileInputStream(sourceFile);
            ANTLRInputStream input = new ANTLRInputStream(inputStream);

            // Create lexer
            SimpleLangLexer lexer = new SimpleLangLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);

            // Create parser
            SimpleLangParser parser = new SimpleLangParser(tokens);

            // Add custom error listener
            parser.removeErrorListeners();
            parser.addErrorListener(new CustomErrorListener());

            // Parse
            ParseTree tree = parser.program();

            // Check for syntax errors
            if (parser.getNumberOfSyntaxErrors() > 0) {
                System.err.println("Compilation failed due to syntax errors");
                cleanupTempFiles(tempCFile);
                System.exit(1);
            }

            // Build AST
            ASTBuilder astBuilder = new ASTBuilder();
            ProgramNode ast = (ProgramNode) tree.accept(astBuilder);

            if (printAST) {
                System.out.println("=== Abstract Syntax Tree ===");
                ast.print(0);
                System.out.println();
            }

            // Semantic analysis
            SemanticAnalyzer analyzer = new SemanticAnalyzer();
            analyzer.analyze(ast);

            if (printSymbolTable) {
                System.out.println("=== Symbol Table ===");
                analyzer.getSymbolTable().print();
                System.out.println();
            }

            // Check for semantic errors
            ErrorCollector errorCollector = analyzer.getErrorCollector();
            if (errorCollector.hasErrors()) {
                errorCollector.printErrors();
                cleanupTempFiles(tempCFile);
                System.exit(1);
            }

            // Code generation
            String baseName = inputFile.replaceAll("\\.[^.]+$", "");
            String outputFile = baseName + ".s";
            CodeGenerator codeGen = new CodeGenerator(outputFile);
            codeGen.generate(ast);

            System.out.println("Compilation successful. Output written to " + outputFile);

            // Generate executable if requested
            generateExecutable(outputFile, baseName);

            // Cleanup
            cleanupTempFiles(tempCFile);

        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            System.exit(1);
        } catch (Exception e) {
            System.err.println("Compilation error: " + e.getMessage());
            if (debugMode) {
                e.printStackTrace();
            }
            System.exit(1);
        }
    }

    private void cleanupTempFiles(String tempCFile) {
        if (tempCFile != null && !keepIntermediateFiles) {
            try {
                Files.deleteIfExists(Paths.get(tempCFile));
            } catch (IOException e) {
                // Ignore cleanup errors
            }
        }
    }

    private void generateExecutable(String asmFile, String baseName) {
        try {
            System.out.println("Assembling and linking...");

            // Assemble
            Process assembler = new ProcessBuilder("as", "-o", baseName + ".o", asmFile)
                    .inheritIO()
                    .start();
            assembler.waitFor();

            if (assembler.exitValue() != 0) {
                System.err.println("Assembly failed");
                return;
            }

            // Link with runtime library
            Process linker = new ProcessBuilder("gcc", "-o", baseName,
                    baseName + ".o", "-L.", "-lsimplert", "-no-pie")
                    .inheritIO()
                    .start();
            linker.waitFor();

            if (linker.exitValue() == 0) {
                System.out.println("Executable created: " + baseName);
            } else {
                System.err.println("Linking failed");
            }

        } catch (Exception e) {
            System.err.println("Could not create executable: " + e.getMessage());
        }
    }

    /**
     * Custom error listener for syntax errors
     */
    private static class CustomErrorListener extends BaseErrorListener {
        @Override
        public void syntaxError(Recognizer<?, ?> recognizer,
                                Object offendingSymbol,
                                int line, int charPositionInLine,
                                String msg,
                                RecognitionException e) {
            System.err.println("syntax:" + line + ":" + charPositionInLine + ": error: " + msg);
        }
    }
}
