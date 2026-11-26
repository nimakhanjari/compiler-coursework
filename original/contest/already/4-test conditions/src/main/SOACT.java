package main;

import main.analysis.ThrowAnalyzer;
import main.ast.nodes.Soact;
import main.visitor.NameAnalyzer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import parsers.SOACTLexer;
import parsers.SOACTParser;

import java.io.IOException;

public class SOACT {
    public static void main(String[] args) throws IOException {

        if (args.length == 0) {
            System.err.println("Please provide the path to the .soc file.");
            return;
        }

        // خواندن فایل .soc و تبدیل به AST
        CharStream reader = CharStreams.fromFileName(args[0]);
        SOACTLexer soactLexer = new SOACTLexer(reader);
        CommonTokenStream tokens = new CommonTokenStream(soactLexer);
        SOACTParser soactParser = new SOACTParser(tokens);
        Soact soact = soactParser.soact().soactRet;

        // اجرای آنالیز نام
        NameAnalyzer nameAnalyzer = new NameAnalyzer();
        nameAnalyzer.visit(soact);

        // بررسی اجرای throw ها با Z3
        ThrowAnalyzer throwAnalyzer = new ThrowAnalyzer();
        throwAnalyzer.analyze(soact);
    }
}
