package main.visitor;

import main.ast.nodes.*;
import main.ast.nodes.declaration.*;
import main.ast.nodes.expression.*;
import main.ast.nodes.expression.binary.*;
import main.ast.nodes.expression.unary.*;
import main.ast.nodes.function.*;
import main.ast.nodes.statement.*;
import main.ast.nodes.type.*;
import main.grammar.SimpleLangBaseVisitor;
import main.grammar.SimpleLangParser;
import java.util.*;

public class ASTBuilder extends SimpleLangBaseVisitor<ASTNode> {

    @Override
    public ASTNode visitProgram(SimpleLangParser.ProgramContext ctx) {
        ProgramNode program = new ProgramNode();
        if (ctx.translationUnit() != null) {
            for (SimpleLangParser.ExternalDeclarationContext ext : ctx.translationUnit().externalDeclaration()) {
                ExternalDeclarationNode decl = (ExternalDeclarationNode) visit(ext);
                if (decl != null) program.addDeclaration(decl);
            }
        }
        return program;
    }

    @Override
    public ASTNode visitExternalDeclaration(SimpleLangParser.ExternalDeclarationContext ctx) {
        if (ctx.functionDefinition() != null) return visit(ctx.functionDefinition());
        if (ctx.declaration() != null) return visit(ctx.declaration());
        return null;
    }

    @Override
    public ASTNode visitFunctionDefinition(SimpleLangParser.FunctionDefinitionContext ctx) {
        List<DeclarationSpecifierNode> spec = ctx.declarationSpecifiers() != null ? visitDeclarationSpecifiers(ctx.declarationSpecifiers()) : null;
        DeclaratorNode decl = (DeclaratorNode) visit(ctx.declarator());
        List<DeclarationNode> locals = null;
        if (ctx.declarationList() != null) {
            locals = new ArrayList<>();
            for (SimpleLangParser.DeclarationContext dctx : ctx.declarationList().declaration())
                locals.add((DeclarationNode) visit(dctx));
        }
        CompoundStatementNode body = (CompoundStatementNode) visit(ctx.compoundStatement());
        return new FunctionDefNode(spec, decl, locals, body);
    }

    @Override
    public ASTNode visitDeclaration(SimpleLangParser.DeclarationContext ctx) {
        if (ctx.staticAssertDeclaration() != null) return null;
        List<DeclarationSpecifierNode> spec = visitDeclarationSpecifiers(ctx.declarationSpecifiers());
        List<InitDeclaratorNode> inits = null;
        if (ctx.initDeclaratorList() != null) {
            inits = new ArrayList<>();
            for (SimpleLangParser.InitDeclaratorContext ic : ctx.initDeclaratorList().initDeclarator())
                inits.add((InitDeclaratorNode) visit(ic));
        }
        return new DeclarationNode(spec, inits);
    }

    private List<DeclarationSpecifierNode> visitDeclarationSpecifiers(SimpleLangParser.DeclarationSpecifiersContext ctx) {
        List<DeclarationSpecifierNode> res = new ArrayList<>();
        for (SimpleLangParser.DeclarationSpecifierContext sp : ctx.declarationSpecifier()) {
            DeclarationSpecifierNode n = visitDeclarationSpecifier(sp);
            if (n != null) res.add(n);
        }
        return res;
    }

    private DeclarationSpecifierNode visitDeclarationSpecifier(SimpleLangParser.DeclarationSpecifierContext ctx) {
        if (ctx.typeSpecifier() != null) return visitTypeSpecifier(ctx.typeSpecifier());
        return null;
    }

    private TypeNode visitTypeSpecifier(SimpleLangParser.TypeSpecifierContext ctx) {
        String t = ctx.getText();
        if ("void".equals(t)) return new PrimitiveTypeNode(PrimitiveTypeNode.PrimitiveType.VOID);
        if ("char".equals(t)) return new PrimitiveTypeNode(PrimitiveTypeNode.PrimitiveType.CHAR);
        if ("short".equals(t)) return new PrimitiveTypeNode(PrimitiveTypeNode.PrimitiveType.SHORT);
        if ("int".equals(t)) return new PrimitiveTypeNode(PrimitiveTypeNode.PrimitiveType.INT);
        if ("long".equals(t)) return new PrimitiveTypeNode(PrimitiveTypeNode.PrimitiveType.LONG);
        if ("float".equals(t)) return new PrimitiveTypeNode(PrimitiveTypeNode.PrimitiveType.FLOAT);
        if ("double".equals(t)) return new PrimitiveTypeNode(PrimitiveTypeNode.PrimitiveType.DOUBLE);
        if (ctx.structOrUnionSpecifier() != null) return visitStructOrUnionSpecifier(ctx.structOrUnionSpecifier());
        if (ctx.enumSpecifier() != null) return visitEnumSpecifier(ctx.enumSpecifier());
        if (ctx.typedefName() != null) return new TypedefNode(ctx.typedefName().getText());
        return null;
    }

    private StructTypeNode visitStructOrUnionSpecifier(SimpleLangParser.StructOrUnionSpecifierContext ctx) {
        boolean isUnion = ctx.structOrUnion().getText().equals("union");
        String tag = ctx.Identifier() != null ? ctx.Identifier().getText() : null;
        List<DeclarationNode> members = null;
        if (ctx.structDeclarationList() != null) {
            members = new ArrayList<>();
            for (SimpleLangParser.StructDeclarationContext sc : ctx.structDeclarationList().structDeclaration())
                members.addAll(visitStructDeclaration(sc));
        }
        return new StructTypeNode(isUnion, tag, members);
    }

    private List<DeclarationNode> visitStructDeclaration(SimpleLangParser.StructDeclarationContext ctx) {
        List<DeclarationNode> result = new ArrayList<>();
        List<DeclarationSpecifierNode> specs = visitSpecifierQualifierList(ctx.specifierQualifierList());
        for (SimpleLangParser.StructDeclaratorContext sc : ctx.structDeclaratorList().structDeclarator()) {
            DirectDeclaratorNode dd = null;
            if (sc.declarator() != null)
                dd = (DirectDeclaratorNode) visit(sc.declarator());
            result.add(new DeclarationNode(specs, dd != null ? Collections.singletonList(new InitDeclaratorNode(null, null)) : null));
        }
        return result;
    }

    private List<DeclarationSpecifierNode> visitSpecifierQualifierList(SimpleLangParser.SpecifierQualifierListContext ctx) {
        List<DeclarationSpecifierNode> result = new ArrayList<>();
        for (SimpleLangParser.SpecifierQualifierContext sp : ctx.specifierQualifier())
            result.add(visitSpecifierQualifier(sp));
        return result;
    }

    private DeclarationSpecifierNode visitSpecifierQualifier(SimpleLangParser.SpecifierQualifierContext ctx) {
        if (ctx.typeSpecifier() != null) return visitTypeSpecifier(ctx.typeSpecifier());
        return null;
    }

    private EnumTypeNode visitEnumSpecifier(SimpleLangParser.EnumSpecifierContext ctx) {
        String tag = ctx.Identifier() != null ? ctx.Identifier().getText() : null;
        List<EnumTypeNode.EnumeratorNode> enumerators = null;
        if (ctx.enumeratorList() != null) {
            enumerators = new ArrayList<>();
            for (SimpleLangParser.EnumeratorContext ec : ctx.enumeratorList().enumerator()) {
                String id = ec.Identifier().getText();
                ExpressionNode val = ec.constantExpression() != null ? (ExpressionNode) visit(ec.constantExpression()) : null;
                enumerators.add(new EnumTypeNode.EnumeratorNode(id, val));
            }
        }
        return new EnumTypeNode(tag, enumerators);
    }

    @Override
    public ASTNode visitInitDeclarator(SimpleLangParser.InitDeclaratorContext ctx) {
        DeclaratorNode decl = (DeclaratorNode) visit(ctx.declarator());
        InitializerNode init = ctx.initializer() != null ? (InitializerNode) visit(ctx.initializer()) : null;
        return new InitDeclaratorNode(decl, init);
    }

    @Override
    public ASTNode visitDeclarator(SimpleLangParser.DeclaratorContext ctx) {
        PointerNode ptr = ctx.pointer() != null ? (PointerNode) visit(ctx.pointer()) : null;
        DirectDeclaratorNode direct = (DirectDeclaratorNode) visit(ctx.directDeclarator());
        return new DeclaratorNode(ptr, direct);
    }
    @Override
    public ASTNode visitDirectDeclarator(SimpleLangParser.DirectDeclaratorContext ctx) {
        if (ctx.Identifier() != null) return new IdentifierDeclaratorNode(ctx.Identifier().getText());
        if (ctx.declarator() != null) return new ParenthesizedDeclaratorNode((DeclaratorNode) visit(ctx.declarator()));
        DirectDeclaratorNode base = (DirectDeclaratorNode) visit(ctx.directDeclarator(0));
        if (ctx.LeftBracket() != null) {
            ExpressionNode size = ctx.assignmentExpression() != null ? (ExpressionNode) visit(ctx.assignmentExpression()) : null;
            return new ArrayDeclaratorNode(base, null, size, false, false);
        }
        if (ctx.LeftParen() != null) {
            List<ParameterNode> params = null;
            boolean varargs = false;
            if (ctx.parameterTypeList() != null) {
                params = visitParameterTypeList(ctx.parameterTypeList());
                varargs = ctx.parameterTypeList().Ellipsis() != null;
            }
            return new FunctionDeclaratorNode(base, params, varargs);
        }
        return base;
    }

    private List<ParameterNode> visitParameterTypeList(SimpleLangParser.ParameterTypeListContext ctx) {
        List<ParameterNode> params = new ArrayList<>();
        for (SimpleLangParser.ParameterDeclarationContext p : ctx.parameterList().parameterDeclaration())
            params.add((ParameterNode) visit(p));
        return params;
    }

    @Override
    public ASTNode visitParameterDeclaration(SimpleLangParser.ParameterDeclarationContext ctx) {
        List<DeclarationSpecifierNode> specs = visitDeclarationSpecifiers(ctx.declarationSpecifiers());
        if (ctx.declarator() != null) return new ParameterNode(specs, (DeclaratorNode) visit(ctx.declarator()));
        if (ctx.abstractDeclarator() != null) return new ParameterNode(specs, (AbstractDeclaratorNode) visit(ctx.abstractDeclarator()));
        return new ParameterNode(specs, (DeclaratorNode) null);
    }

    @Override
    public ASTNode visitPointer(SimpleLangParser.PointerContext ctx) {
        List<TypeNode> tq = null;
        PointerNode next = ctx.pointer() != null ? (PointerNode) visit(ctx.pointer()) : null;
        return new PointerNode(tq, next);
    }

    @Override
    public ASTNode visitAbstractDeclarator(SimpleLangParser.AbstractDeclaratorContext ctx) {
        PointerNode ptr = ctx.pointer() != null ? (PointerNode) visit(ctx.pointer()) : null;
        DirectAbstractDeclaratorNode direct = ctx.directAbstractDeclarator() != null ? (DirectAbstractDeclaratorNode) visit(ctx.directAbstractDeclarator()) : null;
        return new AbstractDeclaratorNode(ptr, direct);
    }

    @Override
    public ASTNode visitDirectAbstractDeclarator(SimpleLangParser.DirectAbstractDeclaratorContext ctx) {
        if (ctx.abstractDeclarator() != null) return new ParenthesizedAbstractDeclaratorNode((AbstractDeclaratorNode) visit(ctx.abstractDeclarator()));
        DirectAbstractDeclaratorNode base = null;
        if (ctx.directAbstractDeclarator() != null) base = (DirectAbstractDeclaratorNode) visit(ctx.directAbstractDeclarator());
        if (ctx.LeftBracket() != null) {
            ExpressionNode size = ctx.assignmentExpression() != null ? (ExpressionNode) visit(ctx.assignmentExpression()) : null;
            return new ArrayAbstractDeclaratorNode(base, null, size, false, false);
        }
        if (ctx.LeftParen() != null) {
            List<ParameterNode> params = null;
            boolean varargs = false;
            if (ctx.parameterTypeList() != null) {
                params = visitParameterTypeList(ctx.parameterTypeList());
                varargs = ctx.parameterTypeList().Ellipsis() != null;
            }
            return new FunctionAbstractDeclaratorNode(base, params, varargs);
        }
        return base;
    }

    @Override
    public ASTNode visitInitializer(SimpleLangParser.InitializerContext ctx) {
        if (ctx.assignmentExpression() != null) return new InitializerNode((ExpressionNode) visit(ctx.assignmentExpression()));
        if (ctx.initializerList() != null) return new InitializerNode((InitializerListNode) visit(ctx.initializerList()));
        return null;
    }

    @Override
    public ASTNode visitInitializerList(SimpleLangParser.InitializerListContext ctx) {
        List<InitializerNode> list = new ArrayList<>();
        for (SimpleLangParser.InitializerContext ic : ctx.initializer())
            list.add((InitializerNode) visit(ic));
        return new InitializerListNode(list);
    }

    @Override
    public ASTNode visitTypeName(SimpleLangParser.TypeNameContext ctx) {
        List<DeclarationSpecifierNode> specs = visitSpecifierQualifierList(ctx.specifierQualifierList());
        AbstractDeclaratorNode abs = ctx.abstractDeclarator() != null ? (AbstractDeclaratorNode) visit(ctx.abstractDeclarator()) : null;
        return new TypeNameNode(specs, abs);
    }

    @Override
    public ASTNode visitCompoundStatement(SimpleLangParser.CompoundStatementContext ctx) {
        List<BlockItemNode> items = null;
        if (ctx.blockItemList() != null) {
            items = new ArrayList<>();
            for (SimpleLangParser.BlockItemContext bi : ctx.blockItemList().blockItem())
                items.add((BlockItemNode) visit(bi));
        }
        return new CompoundStatementNode(items);
    }

    @Override
    public ASTNode visitBlockItem(SimpleLangParser.BlockItemContext ctx) {
        if (ctx.declaration() != null) return visit(ctx.declaration());
        if (ctx.statement() != null) return visit(ctx.statement());
        return null;
    }

    @Override
    public ASTNode visitStatement(SimpleLangParser.StatementContext ctx) {
        if (ctx.compoundStatement() != null) return visit(ctx.compoundStatement());
        if (ctx.expressionStatement() != null) return visit(ctx.expressionStatement());
        if (ctx.selectionStatement() != null) return visit(ctx.selectionStatement());
        if (ctx.iterationStatement() != null) return visit(ctx.iterationStatement());
        if (ctx.jumpStatement() != null) return visit(ctx.jumpStatement());
        return null;
    }

    @Override
    public ASTNode visitExpressionStatement(SimpleLangParser.ExpressionStatementContext ctx) {
        ExpressionNode expr = ctx.expression() != null ? (ExpressionNode) visit(ctx.expression()) : null;
        return new ExpressionStatementNode(expr);
    }

    @Override
    public ASTNode visitSelectionStatement(SimpleLangParser.SelectionStatementContext ctx) {
        if (ctx.If() != null) {
            ExpressionNode cond = (ExpressionNode) visit(ctx.expression());
            StatementNode thenStmt = (StatementNode) visit(ctx.statement(0));
            StatementNode elseStmt = ctx.Else() != null ? (StatementNode) visit(ctx.statement(1)) : null;
            return new IfStatementNode(cond, thenStmt, elseStmt);
        }
        if (ctx.Switch() != null) {
            ExpressionNode expr = (ExpressionNode) visit(ctx.expression());
            StatementNode stmt = (StatementNode) visit(ctx.statement(0));
            return new SwitchStatementNode(expr, stmt);
        }
        return null;
    }

    @Override
    public ASTNode visitIterationStatement(SimpleLangParser.IterationStatementContext ctx) {
        if (ctx.While() != null) {
            ExpressionNode cond = (ExpressionNode) visit(ctx.expression());
            StatementNode stmt = (StatementNode) visit(ctx.statement());
            return new WhileStatementNode(cond, stmt);
        }
        if (ctx.Do() != null) {
            StatementNode stmt = (StatementNode) visit(ctx.statement());
            ExpressionNode cond = (ExpressionNode) visit(ctx.expression());
            return new DoWhileStatementNode(stmt, cond);
        }
        if (ctx.For() != null) {
            ExpressionNode init = null;
            DeclarationNode initDecl = null;
            if (ctx.forCondition() != null) {
                if (ctx.forCondition().forDeclaration() != null) {
                    initDecl = visitForDeclaration(ctx.forCondition().forDeclaration());
                } else if (ctx.forCondition().expression() != null) {
                    init = (ExpressionNode) visit(ctx.forCondition().expression());
                }
            }
            ExpressionNode cond = null;
            if (ctx.forCondition() != null && ctx.forCondition().forExpression(0) != null) {
                cond = (ExpressionNode) visit(ctx.forCondition().forExpression(0));
            }
            ExpressionNode update = null;
            if (ctx.forCondition() != null && ctx.forCondition().forExpression(1) != null) {
                update = (ExpressionNode) visit(ctx.forCondition().forExpression(1));
            }
            StatementNode stmt = (StatementNode) visit(ctx.statement());
            return new ForStatementNode(init, initDecl, cond, update, stmt);
        }
        return null;
    }

    private DeclarationNode visitForDeclaration(SimpleLangParser.ForDeclarationContext ctx) {
        List<DeclarationSpecifierNode> specs = visitDeclarationSpecifiers(ctx.declarationSpecifiers());
        List<InitDeclaratorNode> inits = null;
        if (ctx.initDeclaratorList() != null) {
            inits = new ArrayList<>();
            for (SimpleLangParser.InitDeclaratorContext ic : ctx.initDeclaratorList().initDeclarator())
                inits.add((InitDeclaratorNode) visit(ic));
        }
        return new DeclarationNode(specs, inits);
    }

