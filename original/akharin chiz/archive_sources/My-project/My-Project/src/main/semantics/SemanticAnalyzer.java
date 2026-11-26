package main.semantics;

import main.ast.nodes.*;
import main.ast.nodes.declaration.*;
import main.ast.nodes.expression.*;
import main.ast.nodes.expression.binary.*;
import main.ast.nodes.expression.unary.*;
import main.ast.nodes.function.*;
import main.ast.nodes.statement.*;
import main.ast.nodes.type.*;
import main.symbolTable.*;
import main.symbolTable.types.*;
import main.visitor.BaseASTVisitor;
import main.error.ErrorCollector;
import main.error.CompilerError;
import java.util.*;

/**
 * Semantic analyzer
 */
public class SemanticAnalyzer extends BaseASTVisitor<Void> {
    private SymbolTable symbolTable;
    private TypeChecker typeChecker;
    private ErrorCollector errorCollector;
    private Type currentReturnType;
    private boolean inLoop;
    private boolean inSwitch;
    private Set<String> declaredLabels;
    private Set<String> usedLabels;

    public SemanticAnalyzer() {
        this.symbolTable = new SymbolTable();
        this.typeChecker = new TypeChecker(symbolTable);
        this.errorCollector = new ErrorCollector();
        this.declaredLabels = new HashSet<>();
        this.usedLabels = new HashSet<>();
    }

    public void analyze(ProgramNode program) {
        visit(program);

        // Check for undefined labels
        for (String label : usedLabels) {
            if (!declaredLabels.contains(label)) {
                errorCollector.addError(new CompilerError(
                        CompilerError.ErrorType.SEMANTIC,
                        "Undefined label: " + label,
                        0, 0
                ));
            }
        }
    }

    public SymbolTable getSymbolTable() {
        return symbolTable;
    }

    public ErrorCollector getErrorCollector() {
        return errorCollector;
    }

    @Override
    protected Void defaultValue() {
        return null;
    }

    @Override
    public Void visit(ProgramNode node) {
        for (ExternalDeclarationNode decl : node.getDeclarations()) {
            decl.accept(this);
        }
        return null;
    }

    @Override
    public Void visit(FunctionDefNode node) {
        // Build function type
        Type returnType = buildType(node.getSpecifiers(), null);

        // Get function declarator
        FunctionDeclaratorNode funcDecl = getFunctionDeclarator(node.getDeclarator());
        if (funcDecl == null) {
            errorCollector.addError(new CompilerError(
                    CompilerError.ErrorType.SEMANTIC,
                    "Invalid function definition",
                    node.getLine(), node.getColumn()
            ));
            return null;
        }

        // Get function name
        String funcName = getFunctionName(funcDecl);

        // Build parameter types
        List<Type> paramTypes = new ArrayList<>();
        if (funcDecl.getParameters() != null) {
            for (ParameterNode param : funcDecl.getParameters()) {
                Type paramType = buildType(param.getSpecifiers(),
                        param.getDeclarator() != null ? param.getDeclarator() : null);
                paramTypes.add(paramType);
            }
        }

        // Create function type
        FunctionType funcType = new FunctionType(returnType, paramTypes, funcDecl.hasVarArgs());

        // Check if function already defined
        Symbol existing = symbolTable.lookupSymbol(funcName);
        if (existing != null && existing.isDefined()) {
            errorCollector.addError(new CompilerError(
                    CompilerError.ErrorType.SEMANTIC,
                    "Function '" + funcName + "' already defined",
                    node.getLine(), node.getColumn()
            ));
            return null;
        }

        // Add function to symbol table
        Symbol funcSymbol = new Symbol(funcName, funcType, Symbol.SymbolKind.FUNCTION);
        funcSymbol.setDefined(true);
        funcSymbol.setLine(node.getLine());
        symbolTable.addSymbol(funcSymbol);

        // Enter function scope
        symbolTable.enterScope();

        // Add parameters to scope
        if (funcDecl.getParameters() != null) {
            int i = 0;
            for (ParameterNode param : funcDecl.getParameters()) {
                if (param.getDeclarator() != null) {
                    String paramName = getDeclaratorName(param.getDeclarator());
                    Symbol paramSymbol = new Symbol(paramName, paramTypes.get(i),
                            Symbol.SymbolKind.PARAMETER);
                    symbolTable.addSymbol(paramSymbol);
                }
                i++;
            }
        }

        // Analyze function body
        currentReturnType = returnType;
        node.getBody().accept(this);
        currentReturnType = null;

        // Exit function scope
        symbolTable.exitScope();

        return null;
    }

    @Override
    public Void visit(DeclarationNode node) {
        Type baseType = buildType(node.getSpecifiers(), null);

        if (node.getInitDeclarators() != null) {
            for (InitDeclaratorNode initDecl : node.getInitDeclarators()) {
                DeclaratorNode declarator = initDecl.getDeclarator();
                Type type = buildType(node.getSpecifiers(), declarator);
                String name = getDeclaratorName(declarator);

                // Check for redeclaration in current scope
                Symbol existing = symbolTable.lookupSymbolInCurrentScope(name);
                if (existing != null) {
                    errorCollector.addError(new CompilerError(
                            CompilerError.ErrorType.SEMANTIC,
                            "Redeclaration of '" + name + "'",
                            node.getLine(), node.getColumn()
                    ));
                    continue;
                }

                // Add symbol
                Symbol symbol = new Symbol(name, type, Symbol.SymbolKind.VARIABLE);
                symbol.setLine(node.getLine());
                symbolTable.addSymbol(symbol);

                // Check initializer
                if (initDecl.getInitializer() != null) {
                    checkInitializer(type, initDecl.getInitializer());
                }
            }
        }

        return null;
    }

    @Override
    public Void visit(CompoundStatementNode node) {
        symbolTable.enterScope();

        if (node.getItems() != null) {
            for (BlockItemNode item : node.getItems()) {
                item.accept(this);
            }
        }

        symbolTable.exitScope();
        return null;
    }

    @Override
    public Void visit(IfStatementNode node) {
        node.getCondition().accept(this);
        Type condType = node.getCondition().getType();

        if (condType == null || (!condType.isArithmetic() && !condType.isPointer())) {
            errorCollector.addError(new CompilerError(
                    CompilerError.ErrorType.SEMANTIC,
                    "Invalid condition type in if statement",
                    node.getLine(), node.getColumn()
            ));
        }

        node.getThenStatement().accept(this);

        if (node.getElseStatement() != null) {
            node.getElseStatement().accept(this);
        }

        return null;
    }

    @Override
    public Void visit(WhileStatementNode node) {
        node.getCondition().accept(this);
        Type condType = node.getCondition().getType();

        if (condType == null || (!condType.isArithmetic() && !condType.isPointer())) {
            errorCollector.addError(new CompilerError(
                    CompilerError.ErrorType.SEMANTIC,
                    "Invalid condition type in while statement",
                    node.getLine(), node.getColumn()
            ));
        }

        boolean wasInLoop = inLoop;
        inLoop = true;
        node.getBody().accept(this);
        inLoop = wasInLoop;

        return null;
    }

    @Override
    public Void visit(ForStatementNode node) {
        symbolTable.enterScope();

        if (node.getInitDeclaration() != null) {
            node.getInitDeclaration().accept(this);
        } else if (node.getInit() != null) {
            node.getInit().accept(this);
        }

        if (node.getCondition() != null) {
            node.getCondition().accept(this);
            Type condType = node.getCondition().getType();

            if (condType == null || (!condType.isArithmetic() && !condType.isPointer())) {
                errorCollector.addError(new CompilerError(
                        CompilerError.ErrorType.SEMANTIC,
                        "Invalid condition type in for statement",
                        node.getLine(), node.getColumn()
                ));
            }
        }

        if (node.getUpdate() != null) {
            node.getUpdate().accept(this);
        }

        boolean wasInLoop = inLoop;
        inLoop = true;
        node.getBody().accept(this);
        inLoop = wasInLoop;

        symbolTable.exitScope();
        return null;
    }

    @Override
    public Void visit(ReturnStatementNode node) {
        if (currentReturnType == null) {
            errorCollector.addError(new CompilerError(
                    CompilerError.ErrorType.SEMANTIC,
                    "Return statement outside function",
                    node.getLine(), node.getColumn()
            ));
            return null;
        }

        if (node.getExpression() != null) {
            node.getExpression().accept(this);
            Type exprType = node.getExpression().getType();

            if (currentReturnType.isVoid()) {
                errorCollector.addError(new CompilerError(
                        CompilerError.ErrorType.SEMANTIC,
                        "Return with value in void function",
                        node.getLine(), node.getColumn()
                ));
            } else if (!typeChecker.areTypesCompatible(currentReturnType, exprType)) {
                errorCollector.addError(new CompilerError(
                        CompilerError.ErrorType.SEMANTIC,
                        "Return type mismatch",
                        node.getLine(), node.getColumn()
                ));
            }
        } else if (!currentReturnType.isVoid()) {
            errorCollector.addError(new CompilerError(
                    CompilerError.ErrorType.SEMANTIC,
                    "Return without value in non-void function",
                    node.getLine(), node.getColumn()
            ));
        }

        return null;
    }

    @Override
    public Void visit(BreakStatementNode node) {
        if (!inLoop && !inSwitch) {
            errorCollector.addError(new CompilerError(
                    CompilerError.ErrorType.SEMANTIC,
                    "Break statement outside loop or switch",
                    node.getLine(), node.getColumn()
            ));
        }
        return null;
    }

    @Override
    public Void visit(ContinueStatementNode node) {
        if (!inLoop) {
            errorCollector.addError(new CompilerError(
                    CompilerError.ErrorType.SEMANTIC,
                    "Continue statement outside loop",
                    node.getLine(), node.getColumn()
            ));
        }
        return null;
    }

    @Override
    public Void visit(ExpressionStatementNode node) {
        if (node.getExpression() != null) {
            node.getExpression().accept(this);
        }
        return null;
    }

    // Expression visitors
    @Override
    public Void visit(IdentifierNode node) {
        Symbol symbol = symbolTable.lookupSymbol(node.getName());
        if (symbol == null) {
            errorCollector.addError(new CompilerError(
                    CompilerError.ErrorType.SEMANTIC,
                    "Undefined identifier: " + node.getName(),
                    node.getLine(), node.getColumn()
            ));
            node.setType(new PrimitiveType(PrimitiveType.PrimitiveKind.INT)); // Error recovery
        } else {
            node.setType(symbol.getType());
        }
        return null;
    }

    @Override
    public Void visit(ConstantNode node) {
        switch (node.getConstantType()) {
            case INTEGER:
                node.setType(new PrimitiveType(PrimitiveType.PrimitiveKind.INT));
                break;
            case FLOAT:
                node.setType(new PrimitiveType(PrimitiveType.PrimitiveKind.DOUBLE));
                break;
            case CHARACTER:
                node.setType(new PrimitiveType(PrimitiveType.PrimitiveKind.CHAR));
                break;
        }
        return null;
    }

    @Override
    public Void visit(StringLiteralNode node) {
        // String literals have type char[]
        Type charType = new PrimitiveType(PrimitiveType.PrimitiveKind.CHAR);
        int length = node.getConcatenatedValue().length() + 1; // +1 for null terminator
        node.setType(new ArrayType(charType, length));
        return null;
    }

    @Override
    public Void visit(BinaryExpressionNode node) {
        node.getLeft().accept(this);
        node.getRight().accept(this);

        Type leftType = node.getLeft().getType();
        Type rightType = node.getRight().getType();

        if (leftType == null || rightType == null) {
            return null; // Error already reported
        }

        Type resultType = typeChecker.checkBinaryOperation(
                leftType, rightType, node.getOperator());

        if (resultType == null) {
            errorCollector.addError(new CompilerError(
                    CompilerError.ErrorType.SEMANTIC,
                    "Invalid operands for binary operator " + node.getOperator(),
                    node.getLine(), node.getColumn()
            ));
            resultType = new PrimitiveType(PrimitiveType.PrimitiveKind.INT); // Error recovery
        }

        node.setType(resultType);
        return null;
    }

    @Override
    public Void visit(UnaryExpressionNode node) {
        node.getOperand().accept(this);
        Type operandType = node.getOperand().getType();

        if (operandType == null) {
            return null; // Error already reported
        }

        Type resultType = typeChecker.checkUnaryOperation(
                operandType, node.getOperator());

        if (resultType == null) {
            errorCollector.addError(new CompilerError(
                    CompilerError.ErrorType.SEMANTIC,
                    "Invalid operand for unary operator " + node.getOperator(),
                    node.getLine(), node.getColumn()
            ));
            resultType = operandType; // Error recovery
        }

        // Check lvalue requirement for address-of
        if (node.getOperator() == UnaryExpressionNode.UnaryOperator.ADDRESS_OF &&
                !node.getOperand().isLvalue()) {
            errorCollector.addError(new CompilerError(
                    CompilerError.ErrorType.SEMANTIC,
                    "Cannot take address of non-lvalue",
                    node.getLine(), node.getColumn()
            ));
        }

        node.setType(resultType);
        return null;
    }

    @Override
    public Void visit(AssignmentExpressionNode node) {
        node.getLeft().accept(this);
        node.getRight().accept(this);

        if (!node.getLeft().isLvalue()) {
            errorCollector.addError(new CompilerError(
                    CompilerError.ErrorType.SEMANTIC,
                    "Left side of assignment must be lvalue",
                    node.getLine(), node.getColumn()
            ));
        }

        Type leftType = node.getLeft().getType();
        Type rightType = node.getRight().getType();

        if (leftType == null || rightType == null) {
            return null;
        }

        if (!typeChecker.areTypesCompatible(leftType, rightType)) {
            errorCollector.addError(new CompilerError(
                    CompilerError.ErrorType.SEMANTIC,
                    "Incompatible types in assignment",
                    node.getLine(), node.getColumn()
            ));
        }

        node.setType(leftType);
        return null;
    }

    @Override
    public Void visit(FunctionCallNode node) {
        node.getFunction().accept(this);
        Type funcType = node.getFunction().getType();

        if (funcType == null) {
            return null;
        }

        if (!funcType.isFunction()) {
            errorCollector.addError(new CompilerError(
                    CompilerError.ErrorType.SEMANTIC,
                    "Called object is not a function",
                    node.getLine(), node.getColumn()
            ));
            node.setType(new PrimitiveType(PrimitiveType.PrimitiveKind.INT));
            return null;
        }

        FunctionType functionType = (FunctionType) funcType;
        List<Type> paramTypes = functionType.getParameterTypes();

        // Check argument count
        if (node.getArguments() != null) {
            for (ExpressionNode arg : node.getArguments()) {
                arg.accept(this);
            }

            if (!functionType.hasVarArgs() &&
                    node.getArguments().size() != paramTypes.size()) {
                errorCollector.addError(new CompilerError(
                        CompilerError.ErrorType.SEMANTIC,
                        "Incorrect number of arguments",
                        node.getLine(), node.getColumn()
                ));
            } else {
                // Check argument types
                for (int i = 0; i < Math.min(node.getArguments().size(), paramTypes.size()); i++) {
                    Type argType = node.getArguments().get(i).getType();
                    Type paramType = paramTypes.get(i);

                    if (!typeChecker.areTypesCompatible(paramType, argType)) {
                        errorCollector.addError(new CompilerError(
                                CompilerError.ErrorType.SEMANTIC,
                                "Argument type mismatch",
                                node.getArguments().get(i).getLine(),
                                node.getArguments().get(i).getColumn()
                        ));
                    }
                }
            }
        } else if (!paramTypes.isEmpty() && !functionType.hasVarArgs()) {
            errorCollector.addError(new CompilerError(
                    CompilerError.ErrorType.SEMANTIC,
                    "Too few arguments",
                    node.getLine(), node.getColumn()
            ));
        }

        node.setType(functionType.getReturnType());
        return null;
    }

    // Helper methods
    private Type buildType(List<DeclarationSpecifierNode> specifiers, DeclaratorNode declarator) {
        // Build base type from specifiers
        Type baseType = new PrimitiveType(PrimitiveType.PrimitiveKind.INT); // Default

        for (DeclarationSpecifierNode spec : specifiers) {
            if (spec instanceof PrimitiveTypeNode) {
                PrimitiveTypeNode prim = (PrimitiveTypeNode) spec;
                baseType = new PrimitiveType(convertPrimitiveType(prim.getType()));
            }
            // Handle other type specifiers
        }

        // Apply declarator modifiers
        if (declarator != null) {
            return applyDeclarator(baseType, declarator);
        }

        return baseType;
    }

    private PrimitiveType.PrimitiveKind convertPrimitiveType(PrimitiveTypeNode.PrimitiveType type) {
        switch (type) {
            case VOID: return PrimitiveType.PrimitiveKind.VOID;
            case CHAR: return PrimitiveType.PrimitiveKind.CHAR;
            case SHORT: return PrimitiveType.PrimitiveKind.SHORT;
            case INT: return PrimitiveType.PrimitiveKind.INT;
            case LONG: return PrimitiveType.PrimitiveKind.LONG;
            case FLOAT: return PrimitiveType.PrimitiveKind.FLOAT;
            case DOUBLE: return PrimitiveType.PrimitiveKind.DOUBLE;
            case BOOL: return PrimitiveType.PrimitiveKind.BOOL;
            default: return PrimitiveType.PrimitiveKind.INT;
        }
    }

    private Type applyDeclarator(Type baseType, DeclaratorNode declarator) {
        Type type = baseType;

        // Apply pointer
        if (declarator.getPointer() != null) {
            PointerNode ptr = declarator.getPointer();
            while (ptr != null) {
                type = new PointerType(type);
                ptr = ptr.getPointer();
            }
        }

        // Apply direct declarator
        type = applyDirectDeclarator(type, declarator.getDirectDeclarator());

        return type;
    }

    private Type applyDirectDeclarator(Type baseType, DirectDeclaratorNode directDecl) {
        if (directDecl instanceof ArrayDeclaratorNode) {
            ArrayDeclaratorNode arrayDecl = (ArrayDeclaratorNode) directDecl;
            int size = -1; // TODO: Evaluate constant expression
            Type elementType = applyDirectDeclarator(baseType, arrayDecl.getDeclarator());
            return new ArrayType(elementType, size);
        } else if (directDecl instanceof FunctionDeclaratorNode) {
            FunctionDeclaratorNode funcDecl = (FunctionDeclaratorNode) directDecl;
            // Build function type
            List<Type> paramTypes = new ArrayList<>();
            if (funcDecl.getParameters() != null) {
                for (ParameterNode param : funcDecl.getParameters()) {
                    Type paramType = buildType(param.getSpecifiers(), param.getDeclarator());
                    paramTypes.add(paramType);
                }
            }
            return new FunctionType(baseType, paramTypes, funcDecl.hasVarArgs());
        }

        return baseType;
    }

    private String getDeclaratorName(DeclaratorNode declarator) {
        DirectDeclaratorNode directDecl = declarator.getDirectDeclarator();
        while (directDecl != null) {
            if (directDecl instanceof IdentifierDeclaratorNode) {
                return ((IdentifierDeclaratorNode) directDecl).getIdentifier();
            } else if (directDecl instanceof ArrayDeclaratorNode) {
                directDecl = ((ArrayDeclaratorNode) directDecl).getDeclarator();
            } else if (directDecl instanceof FunctionDeclaratorNode) {
                directDecl = ((FunctionDeclaratorNode) directDecl).getDeclarator();
            } else if (directDecl instanceof ParenthesizedDeclaratorNode) {
                return getDeclaratorName(((ParenthesizedDeclaratorNode) directDecl).getDeclarator());
            } else {
                break;
            }
        }
        return null;
    }

    private FunctionDeclaratorNode getFunctionDeclarator(DeclaratorNode declarator) {
        DirectDeclaratorNode directDecl = declarator.getDirectDeclarator();
        while (directDecl != null) {
            if (directDecl instanceof FunctionDeclaratorNode) {
                return (FunctionDeclaratorNode) directDecl;
            } else if (directDecl instanceof ParenthesizedDeclaratorNode) {
                return getFunctionDeclarator(((ParenthesizedDeclaratorNode) directDecl).getDeclarator());
            } else {
                break;
            }
        }
        return null;
    }

    private String getFunctionName(FunctionDeclaratorNode funcDecl) {
        DirectDeclaratorNode directDecl = funcDecl.getDeclarator();
        while (directDecl != null) {
            if (directDecl instanceof IdentifierDeclaratorNode) {
                return ((IdentifierDeclaratorNode) directDecl).getIdentifier();
            } else if (directDecl instanceof ParenthesizedDeclaratorNode) {
                // Continue looking
                directDecl = ((ParenthesizedDeclaratorNode) directDecl).getDeclarator().getDirectDeclarator();
            } else {
                break;
            }
        }
        return null;
    }

    private void checkInitializer(Type type, InitializerNode initializer) {
        if (initializer.isExpression()) {
            initializer.getExpression().accept(this);
            Type initType = initializer.getExpression().getType();

            if (!typeChecker.areTypesCompatible(type, initType)) {
                errorCollector.addError(new CompilerError(
                        CompilerError.ErrorType.SEMANTIC,
                        "Incompatible types in initialization",
                        initializer.getLine(), initializer.getColumn()
                ));
            }
        } else {
            // Handle initializer list
            InitializerListNode initList = initializer.getInitializerList();
            if (type.isArray()) {
                // Check array initialization
                ArrayType arrayType = (ArrayType) type;
                // TODO: Check each element
            } else if (type.isStruct()) {
                // Check struct initialization
                StructType structType = (StructType) type;
                // TODO: Check each member
            }
        }
    }
}
