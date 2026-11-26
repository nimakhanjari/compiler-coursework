package main.java;

import main.grammar.SimpleLangLexer;
import main.grammar.SimpleLangParser;
import ast.declaration.Program;
import main.grammar.SimpleLangLexer;
import main.grammar.SimpleLangParser;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import visitor.ASTBuilder;

import java.io.IOException;

public class SimpleLang {
    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.err.println("Error: Please provide a file path as an argument");
            System.exit(1);
        }

        CharStream reader = CharStreams.fromFileName(args[0]);
        SimpleLangLexer simpleLangLexer = new SimpleLangLexer(reader);
        CommonTokenStream tokens = new CommonTokenStream(simpleLangLexer);
        SimpleLangParser parser = new SimpleLangParser(tokens);

        SimpleLangParser.ProgramContext programContext = parser.program();

        ASTBuilder astBuilder = new ASTBuilder();
        Program program = (Program) astBuilder.visitProgram(programContext);

        System.out.println("AST built successfully for " + args[0]);
        // You can add more code here to process the AST further
    }
}
