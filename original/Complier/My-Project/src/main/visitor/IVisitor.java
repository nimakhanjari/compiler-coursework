package main.visitor;


import main.ast.nodes.*;
import main.ast.nodes.declaration.*;
import main.ast.nodes.expressions.*;
import main.ast.nodes.statements.*;

public interface IVisitor<T> {
    // Program
    T visit(Program program);

    // Declarations
    T visit(FunctionDeclaration functionDeclaration);
    T visit(VariableDeclaration variableDeclaration);
    T visit(Parameter parameter);

    // Types
    T visit(Type type);
    T visit(ArrayType arrayType);

    // Statements
    T visit(BlockStatement blockStatement);
    T visit(DeclarationStatement declarationStatement);
    T visit(ExpressionStatement expressionStatement);
    T visit(IfStatement ifStatement);
    T visit(WhileStatement whileStatement);
    T visit(DoWhileStatement doWhileStatement);
    T visit(ForStatement forStatement);
    T visit(ReturnStatement returnStatement);
    T visit(JumpStatement jumpStatement);

    // Expressions
    T visit(BinaryExpression binaryExpression);
    T visit(UnaryExpression unaryExpression);
    T visit(IdentifierExpression identifierExpression);
    T visit(LiteralExpression literalExpression);
    T visit(FunctionCallExpression functionCallExpression);
    T visit(AssignmentExpression assignmentExpression);
    T visit(ArrayAccessExpression arrayAccessExpression);
    T visit(CastExpression castExpression);
    T visit(ConditionalExpression conditionalExpression);
}
