package main.visitor;

import main.ast.nodes.*;
import main.ast.nodes.declaration.*;
import main.ast.nodes.expression.*;
import main.ast.nodes.expression.binary.*;
import main.ast.nodes.expression.unary.*;
import main.ast.nodes.function.*;
import main.ast.nodes.statement.*;
import main.ast.nodes.type.*;
import main.grammar.SimpleLangParser;
import main.grammar.SimpleLangBaseVisitor;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;
import java.util.ArrayList;
import java.util.List;

/**
 * Builds AST from parse tree
 */
public class ASTBuilder extends SimpleLangBaseVisitor<ASTNode> {

    @Override
    public ASTNode visitProgram(SimpleLangParser.ProgramContext ctx) {
        ProgramNode program = new ProgramNode();

        if (ctx.translationUnit() != null) {
            SimpleLangParser.TranslationUnitContext tu = ctx.translationUnit();
            for (SimpleLangParser.ExternalDeclarationContext extDecl : tu.externalDeclaration()) {
                ExternalDeclarationNode decl = (ExternalDeclarationNode) visit(extDecl);
                if (decl != null) {
                    program.addDeclaration(decl);
                }
            }
        }

        return program;
    }

    @Override
    public ASTNode visitExternalDeclaration(SimpleLangParser.ExternalDeclarationContext ctx) {
        if (ctx.functionDefinition() != null) {
            return visit(ctx.functionDefinition());
        } else if (ctx.declaration() != null) {
            return visit(ctx.declaration());
        }
        return null; // Empty declaration
    }

    @Override
    public ASTNode visitFunctionDefinition(SimpleLangParser.FunctionDefinitionContext ctx) {
        List<DeclarationSpecifierNode> specifiers = null;
        if (ctx.declarationSpecifiers() != null) {
            specifiers = visitDeclarationSpecifiers(ctx.declarationSpecifiers());
        }

        DeclaratorNode declarator = (DeclaratorNode) visit(ctx.declarator());

        List<DeclarationNode> declarations = null;
        if (ctx.declarationList() != null) {
            declarations = new ArrayList<>();
            for (SimpleLangParser.DeclarationContext decl : ctx.declarationList().declaration()) {
                declarations.add((DeclarationNode) visit(decl));
            }
        }

        CompoundStatementNode body = (CompoundStatementNode) visit(ctx.compoundStatement());

        return new FunctionDefNode(specifiers, declarator, declarations, body);
    }

    @Override
    public ASTNode visitDeclaration(SimpleLangParser.DeclarationContext ctx) {
        if (ctx.staticAssertDeclaration() != null) {
            // Handle static assert
            return null; // Not implemented
        }

        List<DeclarationSpecifierNode> specifiers =
                visitDeclarationSpecifiers(ctx.declarationSpecifiers());

        List<InitDeclaratorNode> initDeclarators = null;
        if (ctx.initDeclaratorList() != null) {
            initDeclarators = new ArrayList<>();
            for (SimpleLangParser.InitDeclaratorContext initDecl :
                    ctx.initDeclaratorList().initDeclarator()) {
                initDeclarators.add((InitDeclaratorNode) visit(initDecl));
            }
        }

        return new DeclarationNode(specifiers, initDeclarators);
    }

    private List<DeclarationSpecifierNode> visitDeclarationSpecifiers(
            SimpleLangParser.DeclarationSpecifiersContext ctx) {
        List<DeclarationSpecifierNode> specifiers = new ArrayList<>();
        for (SimpleLangParser.DeclarationSpecifierContext spec : ctx.declarationSpecifier()) {
            DeclarationSpecifierNode node = visitDeclarationSpecifier(spec);
            if (node != null) {
                specifiers.add(node);
            }
        }
        return specifiers;
    }

    private DeclarationSpecifierNode visitDeclarationSpecifier(
            SimpleLangParser.DeclarationSpecifierContext ctx) {
        if (ctx.typeSpecifier() != null) {
            return visitTypeSpecifier(ctx.typeSpecifier());
        }
        // Handle other specifiers
        return null;
    }

    private TypeNode visitTypeSpecifier(SimpleLangParser.TypeSpecifierContext ctx) {
        if (ctx.getText().equals("void")) {
            return new PrimitiveTypeNode(PrimitiveTypeNode.PrimitiveType.VOID);
        } else if (ctx.getText().equals("char")) {
            return new PrimitiveTypeNode(PrimitiveTypeNode.PrimitiveType.CHAR);
        } else if (ctx.getText().equals("short")) {
            return new PrimitiveTypeNode(PrimitiveTypeNode.PrimitiveType.SHORT);
        } else if (ctx.getText().equals("int")) {
            return new PrimitiveTypeNode(PrimitiveTypeNode.PrimitiveType.INT);
        } else if (ctx.getText().equals("long")) {
            return new PrimitiveTypeNode(PrimitiveTypeNode.PrimitiveType.LONG);
        } else if (ctx.getText().equals("float")) {
            return new PrimitiveTypeNode(PrimitiveTypeNode.PrimitiveType.FLOAT);
        } else if (ctx.getText().equals("double")) {
            return new PrimitiveTypeNode(PrimitiveTypeNode.PrimitiveType.DOUBLE);
        } else if (ctx.structOrUnionSpecifier() != null) {
            return visitStructOrUnionSpecifier(ctx.structOrUnionSpecifier());
        } else if (ctx.enumSpecifier() != null) {
            return visitEnumSpecifier(ctx.enumSpecifier());
        } else if (ctx.typedefName() != null) {
            return new TypedefNode(ctx.typedefName().getText());
        }
        return null;
    }

    private StructTypeNode visitStructOrUnionSpecifier(
            SimpleLangParser.StructOrUnionSpecifierContext ctx) {
        boolean isUnion = ctx.structOrUnion().getText().equals("union");
        String tag = ctx.Identifier() != null ? ctx.Identifier().getText() : null;

        List<DeclarationNode> members = null;
        if (ctx.structDeclarationList() != null) {
            members = new ArrayList<>();
            // Visit struct members
        }

        return new StructTypeNode(isUnion, tag, members);
    }

    private EnumTypeNode visitEnumSpecifier(SimpleLangParser.EnumSpecifierContext ctx) {
        String tag = ctx.Identifier() != null ? ctx.Identifier().getText() : null;

        List<EnumTypeNode.EnumeratorNode> enumerators = null;
        if (ctx.enumeratorList() != null) {
            enumerators = new ArrayList<>();
            // Visit enumerators
        }

        return new EnumTypeNode(tag, enumerators);
    }

    @Override
    public ASTNode visitInitDeclarator(SimpleLangParser.InitDeclaratorContext ctx) {
        DeclaratorNode declarator = (DeclaratorNode) visit(ctx.declarator());
        InitializerNode initializer = null;

        if (ctx.initializer() != null) {
            initializer = (InitializerNode) visit(ctx.initializer());
        }

        return new InitDeclaratorNode(declarator, initializer);
    }

    @Override
    public ASTNode visitDeclarator(SimpleLangParser.DeclaratorContext ctx) {
        PointerNode pointer = null;
        if (ctx.pointer() != null) {
            pointer = (PointerNode) visit(ctx.pointer());
        }

        DirectDeclaratorNode directDeclarator = (DirectDeclaratorNode) visit(ctx.directDeclarator());

        return new DeclaratorNode(pointer, directDeclarator);
    }

    @Override
    public ASTNode visitDirectDeclarator(SimpleLangParser.DirectDeclaratorContext ctx) {
        if (ctx.Identifier() != null) {
            return new IdentifierDeclaratorNode(ctx.Identifier().getText());
        } else if (ctx.declarator() != null) {
            DeclaratorNode declarator = (DeclaratorNode) visit(ctx.declarator());
            return new ParenthesizedDeclaratorNode(declarator);
        }

        // Handle array and function declarators recursively
        DirectDeclaratorNode base = (DirectDeclaratorNode) visit(ctx.directDeclarator(0));

        if (ctx.LeftBracket() != null) {
            // Array declarator
            ExpressionNode size = null;
            if (ctx.assignmentExpression() != null) {
                size = (ExpressionNode) visit(ctx.assignmentExpression());
            }
            return new ArrayDeclaratorNode(base, null, size, false, false);
        } else if (ctx.LeftParen() != null) {
            // Function declarator
            List<ParameterNode> params = null;
            boolean hasVarArgs = false;

            if (ctx.parameterTypeList() != null) {
                params = visitParameterTypeList(ctx.parameterTypeList());
                hasVarArgs = ctx.parameterTypeList().Ellipsis() != null;
            }

            return new FunctionDeclaratorNode(base, params, hasVarArgs);
        }

        return base;
    }

    private List<ParameterNode> visitParameterTypeList(SimpleLangParser.ParameterTypeListContext ctx) {
        List<ParameterNode> params = new ArrayList<>();

        for (SimpleLangParser.ParameterDeclarationContext paramCtx :
                ctx.parameterList().parameterDeclaration()) {
            params.add((ParameterNode) visit(paramCtx));
        }

        return params;
    }

    @Override
    public ASTNode visitParameterDeclaration(SimpleLangParser.ParameterDeclarationContext ctx) {
        List<DeclarationSpecifierNode> specifiers =
                visitDeclarationSpecifiers(ctx.declarationSpecifiers());

        if (ctx.declarator() != null) {
            DeclaratorNode declarator = (DeclaratorNode) visit(ctx.declarator());
            return new ParameterNode(specifiers, declarator);
        } else if (ctx.abstractDeclarator() != null) {
            AbstractDeclaratorNode abstractDeclarator =
                    (AbstractDeclaratorNode) visit(ctx.abstractDeclarator());
            return new ParameterNode(specifiers, abstractDeclarator);
        }

        return new ParameterNode(specifiers, (DeclaratorNode) null);
    }

    @Override
    public ASTNode visitPointer(SimpleLangParser.PointerContext ctx) {
        List<TypeNode> typeQualifiers = null;
        // Handle type qualifiers

        PointerNode nextPointer = null;
        if (ctx.pointer() != null) {
            nextPointer = (PointerNode) visit(ctx.pointer());
        }

        return new PointerNode(typeQualifiers, nextPointer);
    }

    @Override
    public ASTNode visitInitializer(SimpleLangParser.InitializerContext ctx) {
        if (ctx.assignmentExpression() != null) {
            ExpressionNode expr = (ExpressionNode) visit(ctx.assignmentExpression());
            return new InitializerNode(expr);
        } else if (ctx.initializerList() != null) {
            InitializerListNode list = (InitializerListNode) visit(ctx.initializerList());
            return new InitializerNode(list);
        }
        return null;
    }

    // Statement visitors
    @Override
    public ASTNode visitCompoundStatement(SimpleLangParser.CompoundStatementContext ctx) {
        List<BlockItemNode> items = null;

        if (ctx.blockItemList() != null) {
            items = new ArrayList<>();
            for (SimpleLangParser.BlockItemContext item : ctx.blockItemList().blockItem()) {
                BlockItemNode node = (BlockItemNode) visit(item);
                if (node != null) {
                    items.add(node);
                }
            }
        }

        return new CompoundStatementNode(items);
    }

    @Override
    public ASTNode visitBlockItem(SimpleLangParser.BlockItemContext ctx) {
        if (ctx.declaration() != null) {
            return visit(ctx.declaration());
        } else if (ctx.statement() != null) {
            return visit(ctx.statement());
        }
        return null;
    }

    @Override
    public ASTNode visitStatement(SimpleLangParser.StatementContext ctx) {
        if (ctx.labeledStatement() != null) {
            return visit(ctx.labeledStatement());
        } else if (ctx.compoundStatement() != null) {
            return visit(ctx.compoundStatement());
        } else if (ctx.expressionStatement() != null) {
            return visit(ctx.expressionStatement());
        } else if (ctx.selectionStatement() != null) {
            return visit(ctx.selectionStatement());
        } else if (ctx.iterationStatement() != null) {
            return visit(ctx.iterationStatement());
        } else if (ctx.jumpStatement() != null) {
            return visit(ctx.jumpStatement());
        }
        return null;
    }

    @Override
    public ASTNode visitExpressionStatement(SimpleLangParser.ExpressionStatementContext ctx) {
        ExpressionNode expr = null;
        if (ctx.expression() != null) {
            expr = (ExpressionNode) visit(ctx.expression());
        }
        return new ExpressionStatementNode(expr);
    }

    @Override
    public ASTNode visitSelectionStatement(SimpleLangParser.SelectionStatementContext ctx) {
        if (ctx.If() != null) {
            ExpressionNode condition = (ExpressionNode) visit(ctx.expression());
            StatementNode thenStmt = (StatementNode) visit(ctx.statement(0));
            StatementNode elseStmt = null;

            if (ctx.Else() != null) {
                elseStmt = (StatementNode) visit(ctx.statement(1));
            }

            return new IfStatementNode(condition, thenStmt, elseStmt);
        } else if (ctx.Switch() != null) {
            ExpressionNode expr = (ExpressionNode) visit(ctx.expression());
            StatementNode body = (StatementNode) visit(ctx.statement(0));
            return new SwitchStatementNode(expr, body);
        }
        return null;
    }

    @Override
    public ASTNode visitIterationStatement(SimpleLangParser.IterationStatementContext ctx) {
        if (ctx.While() != null && ctx.Do() == null) {
            ExpressionNode condition = (ExpressionNode) visit(ctx.expression());
            StatementNode body = (StatementNode) visit(ctx.statement());
            return new WhileStatementNode(condition, body);
        } else if (ctx.Do() != null) {
            StatementNode body = (StatementNode) visit(ctx.statement());
            ExpressionNode condition = (ExpressionNode) visit(ctx.expression());
            return new DoWhileStatementNode(body, condition);
        } else if (ctx.For() != null) {
            // Handle for loops
            StatementNode body = (StatementNode) visit(ctx.statement());

            if (ctx.declaration() != null) {
                // C99 style for loop with declaration
                DeclarationNode initDecl = (DeclarationNode) visit(ctx.declaration());
                ExpressionNode condition = null;
                if (ctx.expression(0) != null) {
                    condition = (ExpressionNode) visit(ctx.expression(0));
                }
                ExpressionNode update = null;
                if (ctx.expression(1) != null) {
                    update = (ExpressionNode) visit(ctx.expression(1));
                }
                return new ForStatementNode(initDecl, condition, update, body);
            } else {
                // Traditional for loop
                ExpressionNode init = null;
                if (ctx.expression(0) != null) {
                    init = (ExpressionNode) visit(ctx.expression(0));
                }
                ExpressionNode condition = null;
                if (ctx.expression(1) != null) {
                    condition = (ExpressionNode) visit(ctx.expression(1));
                }
                ExpressionNode update = null;
                if (ctx.expression(2) != null) {
                    update = (ExpressionNode) visit(ctx.expression(2));
                }
                return new ForStatementNode(init, condition, update, body);
            }
        }
        return null;
    }

    @Override
    public ASTNode visitJumpStatement(SimpleLangParser.JumpStatementContext ctx) {
        if (ctx.Goto() != null) {
            String label = ctx.Identifier().getText();
            return new GotoStatementNode(label);
        } else if (ctx.Continue() != null) {
            return new ContinueStatementNode();
        } else if (ctx.Break() != null) {
            return new BreakStatementNode();
        } else if (ctx.Return() != null) {
            ExpressionNode expr = null;
            if (ctx.expression() != null) {
                expr = (ExpressionNode) visit(ctx.expression());
            }
            return new ReturnStatementNode(expr);
        }
        return null;
    }

    @Override
    public ASTNode visitLabeledStatement(SimpleLangParser.LabeledStatementContext ctx) {
        StatementNode stmt = (StatementNode) visit(ctx.statement());

        if (ctx.Identifier() != null) {
            String label = ctx.Identifier().getText();
            return new LabelStatementNode(label, stmt);
        } else if (ctx.Case() != null) {
            ExpressionNode value = (ExpressionNode) visit(ctx.constantExpression());
            return new CaseStatementNode(value, stmt);
        } else if (ctx.Default() != null) {
            return new DefaultStatementNode(stmt);
        }

        return null;
    }

    // Expression visitors
    @Override
    public ASTNode visitExpression(SimpleLangParser.ExpressionContext ctx) {
        List<SimpleLangParser.AssignmentExpressionContext> assignments =
                ctx.assignmentExpression();

        if (assignments.size() == 1) {
            return visit(assignments.get(0));
        } else {
            // Comma expression
            List<ExpressionNode> exprs = new ArrayList<>();
            for (SimpleLangParser.AssignmentExpressionContext assign : assignments) {
                exprs.add((ExpressionNode) visit(assign));
            }
            return new CommaExpressionNode(exprs);
        }
    }

    @Override
    public ASTNode visitAssignmentExpression(SimpleLangParser.AssignmentExpressionContext ctx) {
        if (ctx.conditionalExpression() != null) {
            return visit(ctx.conditionalExpression());
        } else {
            ExpressionNode left = (ExpressionNode) visit(ctx.unaryExpression());
            ExpressionNode right = (ExpressionNode) visit(ctx.assignmentExpression());

            AssignmentExpressionNode.AssignmentOperator op =
                    getAssignmentOperator(ctx.assignmentOperator());

            return new AssignmentExpressionNode(left, right, op);
        }
    }

    private AssignmentExpressionNode.AssignmentOperator getAssignmentOperator(
            SimpleLangParser.AssignmentOperatorContext ctx) {
        String op = ctx.getText();
        switch (op) {
            case "=": return AssignmentExpressionNode.AssignmentOperator.ASSIGN;
            case "*=": return AssignmentExpressionNode.AssignmentOperator.MUL_ASSIGN;
            case "/=": return AssignmentExpressionNode.AssignmentOperator.DIV_ASSIGN;
            case "%=": return AssignmentExpressionNode.AssignmentOperator.MOD_ASSIGN;
            case "+=": return AssignmentExpressionNode.AssignmentOperator.ADD_ASSIGN;
            case "-=": return AssignmentExpressionNode.AssignmentOperator.SUB_ASSIGN;
            case "<<=": return AssignmentExpressionNode.AssignmentOperator.LEFT_ASSIGN;
            case ">>=": return AssignmentExpressionNode.AssignmentOperator.RIGHT_ASSIGN;
            case "&=": return AssignmentExpressionNode.AssignmentOperator.AND_ASSIGN;
            case "^=": return AssignmentExpressionNode.AssignmentOperator.XOR_ASSIGN;
            case "|=": return AssignmentExpressionNode.AssignmentOperator.OR_ASSIGN;
            default: throw new RuntimeException("Unknown assignment operator: " + op);
        }
    }

    @Override
    public ASTNode visitConditionalExpression(SimpleLangParser.ConditionalExpressionContext ctx) {
        ExpressionNode condition = (ExpressionNode) visit(ctx.logicalOrExpression());

        if (ctx.expression() != null) {
            ExpressionNode trueExpr = (ExpressionNode) visit(ctx.expression());
            ExpressionNode falseExpr = (ExpressionNode) visit(ctx.conditionalExpression());
            return new ConditionalExpressionNode(condition, trueExpr, falseExpr);
        }

        return condition;
    }

    // Binary expression visitors
    @Override
    public ASTNode visitLogicalOrExpression(SimpleLangParser.LogicalOrExpressionContext ctx) {
        return visitBinaryExpression(ctx.logicalAndExpression(),
                BinaryExpressionNode.BinaryOperator.LOGICAL_OR);
    }

    @Override
    public ASTNode visitLogicalAndExpression(SimpleLangParser.LogicalAndExpressionContext ctx) {
        return visitBinaryExpression(ctx.inclusiveOrExpression(),
                BinaryExpressionNode.BinaryOperator.LOGICAL_AND);
    }

    @Override
    public ASTNode visitInclusiveOrExpression(SimpleLangParser.InclusiveOrExpressionContext ctx) {
        return visitBinaryExpression(ctx.exclusiveOrExpression(),
                BinaryExpressionNode.BinaryOperator.BITWISE_OR);
    }

    @Override
    public ASTNode visitExclusiveOrExpression(SimpleLangParser.ExclusiveOrExpressionContext ctx) {
        return visitBinaryExpression(ctx.andExpression(),
                BinaryExpressionNode.BinaryOperator.BITWISE_XOR);
    }

    @Override
    public ASTNode visitAndExpression(SimpleLangParser.AndExpressionContext ctx) {
        return visitBinaryExpression(ctx.equalityExpression(),
                BinaryExpressionNode.BinaryOperator.BITWISE_AND);
    }

    @Override
    public ASTNode visitEqualityExpression(SimpleLangParser.EqualityExpressionContext ctx) {
        List<SimpleLangParser.RelationalExpressionContext> operands = ctx.relationalExpression();
        ExpressionNode result = (ExpressionNode) visit(operands.get(0));

        for (int i = 1; i < operands.size(); i++) {
            ExpressionNode right = (ExpressionNode) visit(operands.get(i));
            TerminalNode opNode = (TerminalNode) ctx.getChild(2 * i - 1);
            BinaryExpressionNode.BinaryOperator op =
                    opNode.getText().equals("==") ?
                            BinaryExpressionNode.BinaryOperator.EQ :
                            BinaryExpressionNode.BinaryOperator.NE;
            result = new BinaryExpressionNode(result, right, op);
        }

        return result;
    }

    @Override
    public ASTNode visitRelationalExpression(SimpleLangParser.RelationalExpressionContext ctx) {
        List<SimpleLangParser.ShiftExpressionContext> operands = ctx.shiftExpression();
        ExpressionNode result = (ExpressionNode) visit(operands.get(0));

        for (int i = 1; i < operands.size(); i++) {
            ExpressionNode right = (ExpressionNode) visit(operands.get(i));
            TerminalNode opNode = (TerminalNode) ctx.getChild(2 * i - 1);
            BinaryExpressionNode.BinaryOperator op = getRelationalOperator(opNode.getText());
            result = new BinaryExpressionNode(result, right, op);
        }

        return result;
    }

    private BinaryExpressionNode.BinaryOperator getRelationalOperator(String op) {
        switch (op) {
            case "<": return BinaryExpressionNode.BinaryOperator.LT;
            case ">": return BinaryExpressionNode.BinaryOperator.GT;
            case "<=": return BinaryExpressionNode.BinaryOperator.LE;
            case ">=": return BinaryExpressionNode.BinaryOperator.GE;
            default: throw new RuntimeException("Unknown relational operator: " + op);
        }
    }

    @Override
    public ASTNode visitShiftExpression(SimpleLangParser.ShiftExpressionContext ctx) {
        List<SimpleLangParser.AdditiveExpressionContext> operands = ctx.additiveExpression();
        ExpressionNode result = (ExpressionNode) visit(operands.get(0));

        for (int i = 1; i < operands.size(); i++) {
            ExpressionNode right = (ExpressionNode) visit(operands.get(i));
            TerminalNode opNode = (TerminalNode) ctx.getChild(2 * i - 1);
            BinaryExpressionNode.BinaryOperator op =
                    opNode.getText().equals("<<") ?
                            BinaryExpressionNode.BinaryOperator.SHIFT_LEFT :
                            BinaryExpressionNode.BinaryOperator.SHIFT_RIGHT;
            result = new BinaryExpressionNode(result, right, op);
        }

        return result;
    }

    @Override
    public ASTNode visitAdditiveExpression(SimpleLangParser.AdditiveExpressionContext ctx) {
        List<SimpleLangParser.MultiplicativeExpressionContext> operands = ctx.multiplicativeExpression();
        ExpressionNode result = (ExpressionNode) visit(operands.get(0));

        for (int i = 1; i < operands.size(); i++) {
            ExpressionNode right = (ExpressionNode) visit(operands.get(i));
            TerminalNode opNode = (TerminalNode) ctx.getChild(2 * i - 1);
            BinaryExpressionNode.BinaryOperator op =
                    opNode.getText().equals("+") ?
                            BinaryExpressionNode.BinaryOperator.ADD :
                            BinaryExpressionNode.BinaryOperator.SUB;
            result = new BinaryExpressionNode(result, right, op);
        }

        return result;
    }

    @Override
    public ASTNode visitMultiplicativeExpression(SimpleLangParser.MultiplicativeExpressionContext ctx) {
        List<SimpleLangParser.CastExpressionContext> operands = ctx.castExpression();
        ExpressionNode result = (ExpressionNode) visit(operands.get(0));

        for (int i = 1; i < operands.size(); i++) {
            ExpressionNode right = (ExpressionNode) visit(operands.get(i));
            TerminalNode opNode = (TerminalNode) ctx.getChild(2 * i - 1);
            BinaryExpressionNode.BinaryOperator op = getMultiplicativeOperator(opNode.getText());
            result = new BinaryExpressionNode(result, right, op);
        }

        return result;
    }

    private BinaryExpressionNode.BinaryOperator getMultiplicativeOperator(String op) {
        switch (op) {
            case "*": return BinaryExpressionNode.BinaryOperator.MUL;
            case "/": return BinaryExpressionNode.BinaryOperator.DIV;
            case "%": return BinaryExpressionNode.BinaryOperator.MOD;
            default: throw new RuntimeException("Unknown multiplicative operator: " + op);
        }
    }

    // Unary expression visitors
    @Override
    public ASTNode visitCastExpression(SimpleLangParser.CastExpressionContext ctx) {
        if (ctx.unaryExpression() != null) {
            return visit(ctx.unaryExpression());
        } else {
            TypeNameNode typeName = (TypeNameNode) visit(ctx.typeName());
            ExpressionNode expr = (ExpressionNode) visit(ctx.castExpression());
            return new CastExpressionNode(typeName, expr);
        }
    }

    @Override
    public ASTNode visitUnaryExpression(SimpleLangParser.UnaryExpressionContext ctx) {
        if (ctx.postfixExpression() != null) {
            return visit(ctx.postfixExpression());
        } else if (ctx.PlusPlus() != null) {
            ExpressionNode operand = (ExpressionNode) visit(ctx.unaryExpression());
            return new PreIncrementNode(operand);
        } else if (ctx.MinusMinus() != null) {
            ExpressionNode operand = (ExpressionNode) visit(ctx.unaryExpression());
            return new PreDecrementNode(operand);
        } else if (ctx.unaryOperator() != null) {
            UnaryExpressionNode.UnaryOperator op = getUnaryOperator(ctx.unaryOperator());
            ExpressionNode operand = (ExpressionNode) visit(ctx.castExpression());
            return new UnaryExpressionNode(operand, op);
        } else if (ctx.Sizeof() != null) {
            if (ctx.unaryExpression() != null) {
                ExpressionNode expr = (ExpressionNode) visit(ctx.unaryExpression());
                return new SizeofExpressionNode(expr);
            } else {
                TypeNameNode typeName = (TypeNameNode) visit(ctx.typeName());
                return new SizeofTypeNode(typeName);
            }
        }
        return null;
    }

    private UnaryExpressionNode.UnaryOperator getUnaryOperator(
            SimpleLangParser.UnaryOperatorContext ctx) {
        String op = ctx.getText();
        switch (op) {
            case "&": return UnaryExpressionNode.UnaryOperator.ADDRESS_OF;
            case "*": return UnaryExpressionNode.UnaryOperator.DEREFERENCE;
            case "+": return UnaryExpressionNode.UnaryOperator.PLUS;
            case "-": return UnaryExpressionNode.UnaryOperator.MINUS;
            case "~": return UnaryExpressionNode.UnaryOperator.BITWISE_NOT;
            case "!": return UnaryExpressionNode.UnaryOperator.NOT;
            default: throw new RuntimeException("Unknown unary operator: " + op);
        }
    }

    @Override
    public ASTNode visitPostfixExpression(SimpleLangParser.PostfixExpressionContext ctx) {
        ExpressionNode result = (ExpressionNode) visit(ctx.primaryExpression());

        // Handle postfix operators
        for (int i = 1; i < ctx.getChildCount(); i++) {
            ParseTree child = ctx.getChild(i);

            if (child instanceof TerminalNode) {
                TerminalNode term = (TerminalNode) child;
                if (term.getSymbol().getType() == SimpleLangParser.LeftBracket) {
                    // Array access
                    i++; // Skip [
                    ExpressionNode index = (ExpressionNode) visit(ctx.expression(0));
                    result = new BinaryExpressionNode(result, index,
                            BinaryExpressionNode.BinaryOperator.ARRAY_ACCESS);
                    i++; // Skip ]
                } else if (term.getSymbol().getType() == SimpleLangParser.LeftParen) {
                    // Function call
                    i++; // Skip (
                    List<ExpressionNode> args = new ArrayList<>();
                    if (ctx.argumentExpressionList() != null) {
                        args = visitArgumentExpressionList(ctx.argumentExpressionList());
                    }
                    result = new FunctionCallNode(result, args);
                    i++; // Skip )
                } else if (term.getSymbol().getType() == SimpleLangParser.Dot) {
                    // Member access
                    i++; // Skip .
                    String member = ctx.Identifier(0).getText();
                    result = new MemberAccessNode(result, member, false);
                } else if (term.getSymbol().getType() == SimpleLangParser.Arrow) {
                    // Pointer member access
                    i++; // Skip ->
                    String member = ctx.Identifier(0).getText();
                    result = new MemberAccessNode(result, member, true);
                } else if (term.getSymbol().getType() == SimpleLangParser.PlusPlus) {
                    // Post increment
                    result = new PostIncrementNode(result);
                } else if (term.getSymbol().getType() == SimpleLangParser.MinusMinus) {
                    // Post decrement
                    result = new PostDecrementNode(result);
                }
            }
        }

        return result;
    }

    private List<ExpressionNode> visitArgumentExpressionList(
            SimpleLangParser.ArgumentExpressionListContext ctx) {
        List<ExpressionNode> args = new ArrayList<>();
        for (SimpleLangParser.AssignmentExpressionContext expr : ctx.assignmentExpression()) {
            args.add((ExpressionNode) visit(expr));
        }
        return args;
    }

    @Override
    public ASTNode visitPrimaryExpression(SimpleLangParser.PrimaryExpressionContext ctx) {
        if (ctx.Identifier() != null) {
            return new IdentifierNode(ctx.Identifier().getText());
        } else if (ctx.Constant() != null) {
            String value = ctx.Constant().getText();
            ConstantNode.ConstantType type = determineConstantType(value);
            return new ConstantNode(value, type);
        } else if (ctx.StringLiteral() != null && !ctx.StringLiteral().isEmpty()) {
            List<String> values = new ArrayList<>();
            for (TerminalNode str : ctx.StringLiteral()) {
                values.add(str.getText());
            }
            return new StringLiteralNode(values);
        } else if (ctx.expression() != null) {
            return new ParenthesizedExpressionNode((ExpressionNode) visit(ctx.expression()));
        } else if (ctx.typeName() != null) {
            // Compound literal
            TypeNameNode typeName = (TypeNameNode) visit(ctx.typeName());
            InitializerListNode initList = (InitializerListNode) visit(ctx.initializerList());
            return new CompoundLiteralNode(typeName, initList);
        }
        return null;
    }

    private ConstantNode.ConstantType determineConstantType(String value) {
        if (value.startsWith("'")) {
            return ConstantNode.ConstantType.CHARACTER;
        } else if (value.contains(".") || value.toLowerCase().contains("e")) {
            return ConstantNode.ConstantType.FLOAT;
        } else {
            return ConstantNode.ConstantType.INTEGER;
        }
    }

    @Override
    public ASTNode visitTypeName(SimpleLangParser.TypeNameContext ctx) {
        List<DeclarationSpecifierNode> specifiers =
                visitSpecifierQualifierList(ctx.specifierQualifierList());

        AbstractDeclaratorNode abstractDeclarator = null;
        if (ctx.abstractDeclarator() != null) {
            abstractDeclarator = (AbstractDeclaratorNode) visit(ctx.abstractDeclarator());
        }

        return new TypeNameNode(specifiers, abstractDeclarator);
    }

    private List<DeclarationSpecifierNode> visitSpecifierQualifierList(
            SimpleLangParser.SpecifierQualifierListContext ctx) {
        List<DeclarationSpecifierNode> specifiers = new ArrayList<>();
        // Implementation for specifier qualifier list
        return specifiers;
    }

    // Helper method for binary expressions
    private ExpressionNode visitBinaryExpression(List<? extends ParseTree> operands,
                                                 BinaryExpressionNode.BinaryOperator op) {
        ExpressionNode result = (ExpressionNode) visit(operands.get(0));

        for (int i = 1; i < operands.size(); i++) {
            ExpressionNode right = (ExpressionNode) visit(operands.get(i));
            result = new BinaryExpressionNode(result, right, op);
        }

        return result;
    }
}
