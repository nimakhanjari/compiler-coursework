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
 * Visitor interface for AST traversal
 */
public interface ASTVisitor<T> {
    // Program
    T visit(ProgramNode node);

    // Declarations
    T visit(DeclarationNode node);
    T visit(DeclaratorNode node);
    T visit(IdentifierDeclaratorNode node);
    T visit(ArrayDeclaratorNode node);
    T visit(FunctionDeclaratorNode node);
    T visit(ParenthesizedDeclaratorNode node);
    T visit(OldStyleFunctionDeclaratorNode node);
    T visit(PointerNode node);
    T visit(InitDeclaratorNode node);
    T visit(InitializerNode node);
    T visit(InitializerListNode node);
    T visit(DesignatedInitializerNode node);
    T visit(ArrayDesignatorNode node);
    T visit(MemberDesignatorNode node);
    T visit(AbstractDeclaratorNode node);
    T visit(ParenAbstractDeclaratorNode node);
    T visit(ArrayAbstractDeclaratorNode node);
    T visit(FunctionAbstractDeclaratorNode node);

    // Expressions
    T visit(IdentifierNode node);
    T visit(ConstantNode node);
    T visit(StringLiteralNode node);
    T visit(ParenthesizedExpressionNode node);
    T visit(CompoundLiteralNode node);
    T visit(BinaryExpressionNode node);
    T visit(AssignmentExpressionNode node);
    T visit(CommaExpressionNode node);
    T visit(MemberAccessNode node);
    T visit(UnaryExpressionNode node);
    T visit(PreIncrementNode node);
    T visit(PreDecrementNode node);
    T visit(PostIncrementNode node);
    T visit(PostDecrementNode node);
    T visit(SizeofExpressionNode node);
    T visit(SizeofTypeNode node);
    T visit(CastExpressionNode node);
    T visit(ConditionalExpressionNode node);

    // Functions
    T visit(FunctionDefNode node);
    T visit(FunctionCallNode node);
    T visit(ParameterNode node);

    // Statements
    T visit(CompoundStatementNode node);
    T visit(ExpressionStatementNode node);
    T visit(IfStatementNode node);
    T visit(WhileStatementNode node);
    T visit(DoWhileStatementNode node);
    T visit(ForStatementNode node);
    T visit(SwitchStatementNode node);
    T visit(CaseStatementNode node);
    T visit(DefaultStatementNode node);
    T visit(LabelStatementNode node);
    T visit(GotoStatementNode node);
    T visit(BreakStatementNode node);
    T visit(ContinueStatementNode node);
    T visit(ReturnStatementNode node);

    // Types
    T visit(PrimitiveTypeNode node);
    T visit(StructTypeNode node);
    T visit(EnumTypeNode node);
    T visit(TypedefNode node);
    T visit(TypeNameNode node);
}
