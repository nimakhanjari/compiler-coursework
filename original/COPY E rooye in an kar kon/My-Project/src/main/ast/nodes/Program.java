package main.ast.nodes;

import main.visitor.IVisitor;
import java.util.List;

public class Program extends ASTNode {
    private TranslationUnitNode translationUnit;

    public Program(int line, int column, TranslationUnitNode translationUnit) {
        super(line, column);
        this.translationUnit = translationUnit;
    }

    public TranslationUnitNode getTranslationUnit() {
        return translationUnit;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}

