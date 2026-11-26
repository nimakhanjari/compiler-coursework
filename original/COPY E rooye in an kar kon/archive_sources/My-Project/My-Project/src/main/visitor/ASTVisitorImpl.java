package main.visitor;

import main.ast.nodes.*;
import main.ast.nodes.declaration.*;
import main.ast.nodes.expressions.*;
import main.ast.nodes.initializer.*;
import main.ast.nodes.statements.*;
import main.ast.nodes.type.*;

public class ASTVisitorImpl implements IVisitor<Void> {
    @Override
    public Void visit(Program node) {
        System.out.println("Visiting Program");
        if (node.getTranslationUnit() != null) {
            node.getTranslationUnit().accept(this);
        }
        return null;
    }

    @Override
    public Void visit(TranslationUnitNode node) {
        System.out.println("Visiting TranslationUnit");
        for (ExternalDeclarationNode decl : node.getDeclarations()) {
            decl.accept(this);
        }
        return null;
    }

    // Implement all the other visitor methods
    // ...

    @Override
    public Void visit(ExternalDeclarationNode node) {
        System.out.println("Visiting ExternalDeclaration");
        return null;
    }

    // Continue implementing all other visitor methods...
}
