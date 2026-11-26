package main.symbolTable.items;

import main.ast.nodes.declaration.RecordNode;
import main.ast.nodes.declaration.VarDeclaration;
import main.ast.nodes.expression.Expression;

public class VarDeclarationItem extends SymbolTableItem {
    public static final String START_KEY = "VarDeclaration_";

    private VarDeclaration varDeclaration;

    public Expression getAssignedValue() {
        return assignedValue;
    }

    public void setAssignedValue(Expression assignedValue) {
        this.assignedValue = assignedValue;
    }

    private Expression assignedValue;

    public VarDeclarationItem(VarDeclaration varDeclaration) {
        this.varDeclaration = varDeclaration;
    }

    @Override
    public String getKey() {
        return START_KEY + this.varDeclaration.getName().getName();
    }
}
