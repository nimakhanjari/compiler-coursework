package main.visitor;

import main.ast.nodes.*;
import main.ast.nodes.declaration.*;
import main.ast.nodes.expressions.*;
import main.ast.nodes.initializer.*;
import main.ast.nodes.statements.*;
import main.ast.nodes.type.*;
import main.grammar.SimpleLangBaseVisitor;
import main.grammar.SimpleLangParser;
import org.antlr.v4.runtime.Token;

import java.util.ArrayList;
import java.util.List;

public class ASTBuilder extends SimpleLangBaseVisitor<ASTNode> {

    @Override
    public ASTNode visitProgram(SimpleLangParser.ProgramContext ctx) {
        int line = ctx.getStart().getLine();
        int column = ctx.getStart().getCharPositionInLine();

        TranslationUnitNode translationUnit = null;
        if (ctx.translationUnit() != null) {
            translationUnit = (TranslationUnitNode) visit(ctx.translationUnit());
        }

        return new Program(line, column, translationUnit);
    }

    @Override
    public ASTNode visitTranslationUnit(SimpleLangParser.TranslationUnitContext ctx) {
        int line = ctx.getStart().getLine();
        int column = ctx.getStart().getCharPositionInLine();

        List<ExternalDeclarationNode> declarations = new ArrayList<>();
        for (SimpleLangParser.ExternalDeclarationContext declCtx : ctx.externalDeclaration()) {
            declarations.add((ExternalDeclarationNode) visit(declCtx));
        }

        return new TranslationUnitNode(line, column, declarations);
    }

    // Implement the rest of the visitor methods based on your grammar

    @Override
    public ASTNode visitExternalDeclaration(SimpleLangParser.ExternalDeclarationContext ctx) {
        int line = ctx.getStart().getLine();
        int column = ctx.getStart().getCharPositionInLine();

        if (ctx.functionDefinition() != null) {
            return visit(ctx.functionDefinition());
        } else if (ctx.declaration() != null) {
            return visit(ctx.declaration());
        } else {
            // Just a semicolon
            return new ExternalDeclarationNode(line, column);
        }
    }

    // Continue implementing all other visitor methods...
}
