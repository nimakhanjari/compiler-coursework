import main.ast.nodes.ASTNode;
import main.ast.nodes.Program;
import main.grammar.SimpleLangLexer;
import main.grammar.SimpleLangParser;
import main.visitor.ASTBuilder;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import java.io.IOException;

public class SimpleLang {
    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("Usage: java SimpleLang <input-file>");
            System.exit(1);
        }

        CharStream reader = CharStreams.fromFileName(args[0]);
        SimpleLangLexer simpleLangLexer = new SimpleLangLexer(reader);
        CommonTokenStream tokens = new CommonTokenStream(simpleLangLexer);
        SimpleLangParser parser = new SimpleLangParser(tokens);

        // Parse the input and get the program context
        SimpleLangParser.ProgramContext programContext = parser.program();

        // Build AST
        ASTBuilder astBuilder = new ASTBuilder();
        ASTNode ast = astBuilder.visitProgram(programContext);

        if (ast instanceof Program) {
            Program program = (Program) ast;
            System.out.println("AST construction successful!");
            System.out.println("Program has " + program.getStatements().size() + " statements.");
        } else {
            System.err.println("Failed to construct AST properly.");
        }
    }
}
