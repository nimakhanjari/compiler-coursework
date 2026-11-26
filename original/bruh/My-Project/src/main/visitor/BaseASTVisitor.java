package main.visitor;

import main.ast.nodes.*;
import main.ast.nodes.declaration.*;
import main.ast.nodes.expression.*;
import main.ast.nodes.expression.binary.*;
import main.ast.nodes.expression.unary.*;
import main.ast.nodes.function.*;
import main.ast.nodes.statement.*;
import main.ast.nodes.type.*;

/**
 * Base visitor implementation with default behavior
 */
public abstract class BaseASTVisitor<T> implements ASTVisitor<T> {
    protected abstract T defaultValue();

    @Override
    public T visit(ProgramNode node) {
        return defaultValue();
    }

    @Override
    public T visit(DeclarationNode node) {
        return defaultValue();
    }

    @Override
    public T visit(DeclaratorNode node) {
        return defaultValue();
    }

    @Override
    public T visit(IdentifierDeclaratorNode node) {
        return defaultValue();
    }

    @Override
    public T visit(ArrayDeclaratorNode node) {
        return defaultValue();
    }

    @Override
    public T visit(FunctionDeclaratorNode node) {
        return defaultValue();
    }

    @Override
    public T visit(ParenthesizedDeclaratorNode node) {
        return defaultValue();
    }

    @Override
    public T visit(OldStyleFunctionDeclaratorNode node) {
        return defaultValue();
    }

    @Override
    public T visit(PointerNode node) {
        return defaultValue();
    }

    @Override
    public T visit(InitDeclaratorNode node) {
        return defaultValue();
    }

    @Override
    public T visit(InitializerNode node) {
        return defaultValue();
    }

    @Override
    public T visit(InitializerListNode node) {
        return defaultValue();
    }

    @Override
    public T visit(DesignatedInitializerNode node) {
        return defaultValue();
    }

    @Override
    public T visit(ArrayDesignatorNode node) {
        return defaultValue();
    }

    @Override
    public T visit(MemberDesignatorNode node) {
        return defaultValue();
    }

    @Override
    public T visit(AbstractDeclaratorNode node) {
        return defaultValue();
    }

    @Override
    public T visit(ParenAbstractDeclaratorNode node) {
        return defaultValue();
    }

    @Override
    public T visit(ArrayAbstractDeclaratorNode node) {
        return defaultValue();
    }

    @Override
    public T visit(FunctionAbstractDeclaratorNode node) {
        return defaultValue();
    }

    @Override
    public T visit(IdentifierNode node) {
        return defaultValue();
    }

    @Override
    public T visit(ConstantNode node) {
        return defaultValue();
    }

    @Override
    public T visit(StringLiteralNode node) {
        return defaultValue();
    }

    @Override
    public T visit(ParenthesizedExpressionNode node) {
        return defaultValue();
    }

    @Override
    public T visit(CompoundLiteralNode node) {
        return defaultValue();
    }

    @Override
    public T visit(BinaryExpressionNode node) {
        return defaultValue();
    }

    @Override
    public T visit(AssignmentExpressionNode node) {
        return defaultValue();
    }

    @Override
    public T visit(CommaExpressionNode node) {
        return defaultValue();
    }

    @Override
    public T visit(MemberAccessNode node) {
        return defaultValue();
    }

    @Override
    public T visit(UnaryExpressionNode node) {
        return defaultValue();
    }

    @Override
    public T visit(PreIncrementNode node) {
        return defaultValue();
    }

    @Override
    public T visit(PreDecrementNode node) {
        return defaultValue();
    }

    @Override
    public T visit(PostIncrementNode node) {
        return defaultValue();
    }

    @Override
    public T visit(PostDecrementNode node) {
        return defaultValue();
    }

    @Override
    public T visit(SizeofExpressionNode node) {
        return defaultValue();
    }

    @Override
    public T visit(SizeofTypeNode node) {
        return defaultValue();
    }

    @Override
    public T visit(CastExpressionNode node) {
        return defaultValue();
    }

    @Override
    public T visit(ConditionalExpressionNode node) {
        return defaultValue();
    }

    @Override
    public T visit(FunctionDefNode node) {
        return defaultValue();
    }

    @Override
    public T visit(FunctionCallNode node) {
        return defaultValue();
    }

    @Override
    public T visit(ParameterNode node) {
        return defaultValue();
    }

    @Override
    public T visit(CompoundStatementNode node) {
        return defaultValue();
    }

    @Override
    public T visit(ExpressionStatementNode node) {
        return defaultValue();
    }

    @Override
    public T visit(IfStatementNode node) {
        return defaultValue();
    }

    @Override
    public T visit(WhileStatementNode node) {
        return defaultValue();
    }

    @Override
    public T visit(DoWhileStatementNode node) {
        return defaultValue();
    }

    @Override
    public T visit(ForStatementNode node) {
        return defaultValue();
    }

    @Override
    public T visit(SwitchStatementNode node) {
        return defaultValue();
    }

    @Override
    public T visit(CaseStatementNode node) {
        return defaultValue();
    }

    @Override
    public T visit(DefaultStatementNode node) {
        return defaultValue();
    }

    @Override
    public T visit(LabelStatementNode node) {
        return defaultValue();
    }

    @Override
    public T visit(GotoStatementNode node) {
        return defaultValue();
    }

    @Override
    public T visit(BreakStatementNode node) {
        return defaultValue();
    }

    @Override
    public T visit(ContinueStatementNode node) {
        return defaultValue();
    }

    @Override
    public T visit(ReturnStatementNode node) {
        return defaultValue();
    }

    @Override
    public T visit(PrimitiveTypeNode node) {
        return defaultValue();
    }

    @Override
    public T visit(StructTypeNode node) {
        return defaultValue();
    }

    @Override
    public T visit(EnumTypeNode node) {
        return defaultValue();
    }

    @Override
    public T visit(TypedefNode node) {
        return defaultValue();
    }

    @Override
    public T visit(TypeNameNode node) {
        return defaultValue();
    }
}
