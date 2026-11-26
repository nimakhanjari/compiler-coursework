package main.visitor;

import main.ast.nodes.*;
import main.ast.nodes.declaration.*;
import main.ast.nodes.expressions.*;
import main.ast.nodes.statements.*;

// A base implementation that does nothing but traverses the tree
public class ASTVisitorImpl<T> implements IVisitor<T> {

    @Override
    public T visit(Program program) {
        for (Statement stmt : program.getStatements()) {
            stmt.accept(this);
        }
        return null;
    }

    @Override
    public T visit(FunctionDeclaration functionDeclaration) {
        functionDeclaration.getReturnType().accept(this);

        for (Parameter param : functionDeclaration.getParameters()) {
            param.accept(this);
        }

        if (functionDeclaration.getBody() != null) {
            functionDeclaration.getBody().accept(this);
        }

        return null;
    }

    @Override
    public T visit(VariableDeclaration variableDeclaration) {
        variableDeclaration.getType().accept(this);

        if (variableDeclaration.getInitialValue() != null) {
            variableDeclaration.getInitialValue().accept(this);
        }

        return null;
    }

    @Override
    public T visit(Parameter parameter) {
        parameter.getType().accept(this);
        return null;
    }

    @Override
    public T visit(Type type) {
        return null; // Leaf node
    }

    @Override
    public T visit(ArrayType arrayType) {
        arrayType.getElementType().accept(this);

        if (arrayType.getSize() != null) {
            arrayType.getSize().accept(this);
        }

        return null;
    }

    @Override
    public T visit(BlockStatement blockStatement) {
        for (Statement stmt : blockStatement.getStatements()) {
            stmt.accept(this);
        }
        return null;
    }

    @Override
    public T visit(DeclarationStatement declarationStatement) {
        for (VariableDeclaration varDecl : declarationStatement.getDeclarations()) {
            varDecl.accept(this);
        }
        return null;
    }

    @Override
    public T visit(ExpressionStatement expressionStatement) {
        if (expressionStatement.getExpression() != null) {
            expressionStatement.getExpression().accept(this);
        }
        return null;
    }

    @Override
    public T visit(IfStatement ifStatement) {
        ifStatement.getCondition().accept(this);
        ifStatement.getThenBody().accept(this);

        if (ifStatement.getElseBody() != null) {
            ifStatement.getElseBody().accept(this);
        }

        return null;
    }

    @Override
    public T visit(WhileStatement whileStatement) {
        whileStatement.getCondition().accept(this);
        whileStatement.getBody().accept(this);
        return null;
    }

    @Override
    public T visit(DoWhileStatement doWhileStatement) {
        doWhileStatement.getBody().accept(this);
        doWhileStatement.getCondition().accept(this);
        return null;
    }

    @Override
    public T visit(ForStatement forStatement) {
        if (forStatement.getInitialization() != null) {
            forStatement.getInitialization().accept(this);
        }

        if (forStatement.getCondition() != null) {
            forStatement.getCondition().accept(this);
        }

        for (Expression update : forStatement.getUpdates()) {
            update.accept(this);
        }

        forStatement.getBody().accept(this);
        return null;
    }

    @Override
    public T visit(ReturnStatement returnStatement) {
        if (returnStatement.getExpression() != null) {
            returnStatement.getExpression().accept(this);
        }
        return null;
    }

    @Override
    public T visit(JumpStatement jumpStatement) {
        return null; // Leaf node
    }

    @Override
    public T visit(BinaryExpression binaryExpression) {
        binaryExpression.getLeft().accept(this);
        binaryExpression.getRight().accept(this);
        return null;
    }

    @Override
    public T visit(UnaryExpression unaryExpression) {
        unaryExpression.getOperand().accept(this);
        return null;
    }

    @Override
    public T visit(IdentifierExpression identifierExpression) {
        return null; // Leaf node
    }

    @Override
    public T visit(LiteralExpression literalExpression) {
        return null; // Leaf node
    }

    @Override
    public T visit(FunctionCallExpression functionCallExpression) {
        functionCallExpression.getFunction().accept(this);

        for (Expression arg : functionCallExpression.getArguments()) {
            arg.accept(this);
        }

        return null;
    }

    @Override
    public T visit(AssignmentExpression assignmentExpression) {
        assignmentExpression.getLhs().accept(this);
        assignmentExpression.getRhs().accept(this);
        return null;
    }

    @Override
    public T visit(ArrayAccessExpression arrayAccessExpression) {
        arrayAccessExpression.getArray().accept(this);
        arrayAccessExpression.getIndex().accept(this);
        return null;
    }

    @Override
    public T visit(CastExpression castExpression) {
        castExpression.getTargetType().accept(this);
        castExpression.getExpression().accept(this);
        return null;
    }

    @Override
    public T visit(ConditionalExpression conditionalExpression) {
        conditionalExpression.getCondition().accept(this);
        conditionalExpression.getThenExpr().accept(this);
        conditionalExpression.getElseExpr().accept(this);
        return null;
    }
}
