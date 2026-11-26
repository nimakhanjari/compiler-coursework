package main.visitor;

import main.ast.nodes.*;
import main.ast.nodes.declaration.*;
import main.ast.nodes.expressions.*;
import main.ast.nodes.initializer.*;
import main.ast.nodes.statements.*;
import main.ast.nodes.type.*;

public interface IVisitor<T> {
    // Program structure
    T visit(Program node);
    T visit(TranslationUnitNode node);
    T visit(ExternalDeclarationNode node);
    T visit(FunctionDefinitionNode node);

    // Declaration nodes
    T visit(DeclarationNode node);
    T visit(DeclarationListNode node);
    T visit(DeclarationSpecifiersNode node);
    T visit(DeclarationSpecifierNode node);
    T visit(TypedefNode node);
    T visit(ConstNode node);
    T visit(InitDeclaratorListNode node);
    T visit(InitDeclaratorNode node);
    T visit(TypeSpecifierNode node);
    T visit(PrimitiveTypeNode node);
    T visit(UserTypeNode node);
    T visit(DeclaratorNode node);
    T visit(DirectDeclaratorNode node);
    T visit(PointerNode node);
    T visit(ParameterListNode node);
    T visit(ParameterDeclarationNode node);
    T visit(IdentifierListNode node);

    // Type nodes
    T visit(TypeNameNode node);
    T visit(SpecifierQualifierListNode node);
    T visit(AbstractDeclaratorNode node);
    T visit(DirectAbstractDeclaratorNode node);

    // Initializer nodes
    T visit(ExpressionInitializerNode node);
    T visit(ListInitializerNode node);
    T visit(InitializerListNode node);
    T visit(DesignatedInitializerNode node);
    T visit(DesignationNode node);
    T visit(ArrayDesignatorNode node);
    T visit(FieldDesignatorNode node);

    // Statement nodes
    T visit(CompoundStatementNode node);
    T visit(BlockItemNode node);
    T visit(ExpressionStatementNode node);
    T visit(IfStatementNode node);
    T visit(WhileStatementNode node);
    T visit(DoWhileStatementNode node);
    T visit(ForStatementNode node);
    T visit(ForConditionNode node);
    T visit(ForDeclarationNode node);
    T visit(ForExpressionNode node);
    T visit(ContinueStatementNode node);
    T visit(BreakStatementNode node);
    T visit(ReturnStatementNode node);

    // Expression nodes
    T visit(IdentifierNode node);
    T visit(IntegerConstantNode node);
    T visit(FloatingConstantNode node);
    T visit(CharacterConstantNode node);
    T visit(StringLiteralNode node);
    T visit(ParenExpressionNode node);
    T visit(ArrayAccessNode node);
    T visit(FunctionCallNode node);
    T visit(ArgumentExpressionListNode node);
    T visit(PostfixIncrementNode node);
    T visit(PostfixDecrementNode node);
    T visit(PrefixOperatorNode node);
    T visit(UnaryOperatorNode node);
    T visit(CastExpressionNode node);
    T visit(BinaryExpressionNode node);
    T visit(LogicalExpressionNode node);
    T visit(ConditionalExpressionNode node);
    T visit(AssignmentExpressionNode node);
    T visit(CommaExpressionNode node);
}
