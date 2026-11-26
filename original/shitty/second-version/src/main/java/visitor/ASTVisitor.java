package visitor;

import ast.declaration.*;
import ast.expression.*;
import ast.statement.*;
import ast.type.*;

public interface ASTVisitor<T> {
    // Declarations
    T visit(Program node);
    T visit(FunctionDeclaration node);
    T visit(MainFunction node);

    // Statements
    T visit(AssignmentStatement node);
    T visit(IfStatement node);
    T visit(VarDeclaration node);
    T visit(FunctionCallStatement node);
    T visit(ReturnStatement node);

    // Expressions
    T visit(BinaryExpression node);
    T visit(UnaryExpression node);
    T visit(FunctionCallExpression node);
    T visit(IdentifierExpression node);
    T visit(IntLiteral node);
    T visit(BoolLiteral node);
    T visit(StringLiteral node);
    T visit(DoubleLiteral node);

    // Types
    T visit(PrimitiveType node);
}
