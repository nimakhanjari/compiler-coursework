package main.codegen;

import main.ast.nodes.*;
import main.ast.nodes.declaration.*;
import main.ast.nodes.expression.*;
import main.ast.nodes.expression.binary.*;
import main.ast.nodes.expression.unary.*;
import main.ast.nodes.function.*;
import main.ast.nodes.statement.*;
import main.ast.nodes.type.*;
import main.symbolTable.types.*;
import main.visitor.BaseASTVisitor;
import java.io.*;
import java.util.*;

/**
 * x86-64 assembly code generator
 */
public class CodeGenerator extends BaseASTVisitor<Void> {
    private PrintWriter output;
    private int labelCount = 0;
    private String currentFunction;
    private Map<String, Integer> localOffsets;
    private int currentOffset;
    private Stack<String> breakLabels;
    private Stack<String> continueLabels;

    // x86-64 registers
    private static final String[] PARAM_REGS = {"%rdi", "%rsi", "%rdx", "%rcx", "%r8", "%r9"};

    public CodeGenerator(String outputFile) throws IOException {
        this.output = new PrintWriter(new FileWriter(outputFile));
        this.localOffsets = new HashMap<>();
        this.breakLabels = new Stack<>();
        this.continueLabels = new Stack<>();
    }

    public void generate(ProgramNode program) {
        // Generate assembly header
        output.println(".intel_syntax noprefix");
        output.println();

        // Visit the program
        visit(program);

        output.close();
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
        // Get function name
        String funcName = getFunctionName(node);
        currentFunction = funcName;

        // Generate function header
        output.println(".globl " + funcName);
        output.println(".type " + funcName + ", @function");
        output.println(funcName + ":");

        // Function prologue
        output.println("    push rbp");
        output.println("    mov rbp, rsp");

        // Reset local variables
        localOffsets.clear();
        currentOffset = 0;

        // Allocate space for parameters
        FunctionDeclaratorNode funcDecl = getFunctionDeclarator(node.getDeclarator());
        if (funcDecl != null && funcDecl.getParameters() != null) {
            int paramIndex = 0;
            for (ParameterNode param : funcDecl.getParameters()) {
                if (param.getDeclarator() != null) {
                    String paramName = getDeclaratorName(param.getDeclarator());

                    if (paramIndex < 6) {
                        // First 6 parameters in registers
                        currentOffset -= 8;
                        localOffsets.put(paramName, currentOffset);
                        output.println("    mov QWORD PTR [rbp" + currentOffset + "], " +
                                PARAM_REGS[paramIndex]);
                    } else {
                        // Additional parameters on stack
                        int stackOffset = 16 + (paramIndex - 6) * 8;
                        localOffsets.put(paramName, stackOffset);
                    }

                    paramIndex++;
                }
            }
        }

        // Generate function body
        node.getBody().accept(this);

        // Function epilogue
        output.println("    leave");
        output.println("    ret");
        output.println();

        return null;
    }

    @Override
    public Void visit(DeclarationNode node) {
        // Handle local variable declarations
        if (node.getInitDeclarators() != null) {
            for (InitDeclaratorNode initDecl : node.getInitDeclarators()) {
                String name = getDeclaratorName(initDecl.getDeclarator());

                // Allocate space
                currentOffset -= 8; // Assume 8 bytes for simplicity
                localOffsets.put(name, currentOffset);

                // Handle initialization
                if (initDecl.getInitializer() != null &&
                        initDecl.getInitializer().isExpression()) {
                    initDecl.getInitializer().getExpression().accept(this);
                    output.println("    mov QWORD PTR [rbp" + currentOffset + "], rax");
                }
            }
        }

        // Adjust stack pointer if needed
        if (currentOffset < 0) {
            output.println("    sub rsp, " + (-currentOffset));
        }

        return null;
    }

    @Override
    public Void visit(CompoundStatementNode node) {
        if (node.getItems() != null) {
            for (BlockItemNode item : node.getItems()) {
                item.accept(this);
            }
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

    @Override
    public Void visit(IfStatementNode node) {
        String elseLabel = generateLabel();
        String endLabel = generateLabel();

        // Evaluate condition
        node.getCondition().accept(this);
        output.println("    test rax, rax");
        output.println("    jz " + elseLabel);

        // Then branch
        node.getThenStatement().accept(this);
        output.println("    jmp " + endLabel);

        // Else branch
        output.println(elseLabel + ":");
        if (node.getElseStatement() != null) {
            node.getElseStatement().accept(this);
        }

        output.println(endLabel + ":");
        return null;
    }

    @Override
    public Void visit(WhileStatementNode node) {
        String loopLabel = generateLabel();
        String endLabel = generateLabel();

        continueLabels.push(loopLabel);
        breakLabels.push(endLabel);

        output.println(loopLabel + ":");

        // Evaluate condition
        node.getCondition().accept(this);
        output.println("    test rax, rax");
        output.println("    jz " + endLabel);

        // Loop body
        node.getBody().accept(this);
        output.println("    jmp " + loopLabel);

        output.println(endLabel + ":");

        continueLabels.pop();
        breakLabels.pop();

        return null;
    }

    @Override
    public Void visit(ForStatementNode node) {
        String loopLabel = generateLabel();
        String continueLabel = generateLabel();
        String endLabel = generateLabel();

        continueLabels.push(continueLabel);
        breakLabels.push(endLabel);

        // Initialization
        if (node.getInit() != null) {
            node.getInit().accept(this);
        } else if (node.getInitDeclaration() != null) {
            node.getInitDeclaration().accept(this);
        }

        output.println(loopLabel + ":");

        // Condition
        if (node.getCondition() != null) {
            node.getCondition().accept(this);
            output.println("    test rax, rax");
            output.println("    jz " + endLabel);
        }

        // Body
        node.getBody().accept(this);

        output.println(continueLabel + ":");

        // Update
        if (node.getUpdate() != null) {
            node.getUpdate().accept(this);
        }

        output.println("    jmp " + loopLabel);
        output.println(endLabel + ":");

        continueLabels.pop();
        breakLabels.pop();

        return null;
    }

    @Override
    public Void visit(ReturnStatementNode node) {
        if (node.getExpression() != null) {
            node.getExpression().accept(this);
        } else {
            output.println("    xor rax, rax");
        }

        output.println("    leave");
        output.println("    ret");

        return null;
    }

    @Override
    public Void visit(BreakStatementNode node) {
        if (!breakLabels.isEmpty()) {
            output.println("    jmp " + breakLabels.peek());
        }
        return null;
    }

    @Override
    public Void visit(ContinueStatementNode node) {
        if (!continueLabels.isEmpty()) {
            output.println("    jmp " + continueLabels.peek());
        }
        return null;
    }

    // Expression code generation
    @Override
    public Void visit(IdentifierNode node) {
        Integer offset = localOffsets.get(node.getName());
        if (offset != null) {
            output.println("    mov rax, QWORD PTR [rbp" +
                    (offset < 0 ? "" : "+") + offset + "]");
        } else {
            // Global variable
            output.println("    mov rax, QWORD PTR [" + node.getName() + "]");
        }
        return null;
    }

    @Override
    public Void visit(ConstantNode node) {
        switch (node.getConstantType()) {
            case INTEGER:
                output.println("    mov rax, " + node.getValue());
                break;
            case CHARACTER:
                // Convert character to integer
                String charValue = node.getValue();
                if (charValue.startsWith("'") && charValue.endsWith("'")) {
                    char c = charValue.charAt(1);
                    output.println("    mov rax, " + (int)c);
                }
                break;
            case FLOAT:
                // Handle floating point constants
                // For simplicity, we'll skip proper float handling
                output.println("    mov rax, 0  ; float not implemented");
                break;
        }
        return null;
    }

    @Override
    public Void visit(StringLiteralNode node) {
        // Generate string in data section
        String label = generateLabel();
        output.println(".section .rodata");
        output.println(label + ":");
        output.println("    .string \"" + escapeString(node.getConcatenatedValue()) + "\"");
        output.println(".text");

        // Load address
        output.println("    lea rax, [" + label + "]");

        return null;
    }

    @Override
    public Void visit(BinaryExpressionNode node) {
        // Evaluate operands
        node.getLeft().accept(this);
        output.println("    push rax");

        node.getRight().accept(this);
        output.println("    mov rdx, rax");
        output.println("    pop rax");

        // Perform operation
        switch (node.getOperator()) {
            case ADD:
                output.println("    add rax, rdx");
                break;
            case SUB:
                output.println("    sub rax, rdx");
                break;
            case MUL:
                output.println("    imul rax, rdx");
                break;
            case DIV:
                output.println("    cqo");
                output.println("    idiv rdx");
                break;
            case MOD:
                output.println("    cqo");
                output.println("    idiv rdx");
                output.println("    mov rax, rdx");
                break;
            case LT:
                output.println("    cmp rax, rdx");
                output.println("    setl al");
                output.println("    movzx rax, al");
                break;
            case GT:
                output.println("    cmp rax, rdx");
                output.println("    setg al");
                output.println("    movzx rax, al");
                break;
            case LE:
                output.println("    cmp rax, rdx");
                output.println("    setle al");
                output.println("    movzx rax, al");
                break;
            case GE:
                output.println("    cmp rax, rdx");
                output.println("    setge al");
                output.println("    movzx rax, al");
                break;
            case EQ:
                output.println("    cmp rax, rdx");
                output.println("    sete al");
                output.println("    movzx rax, al");
                break;
            case NE:
                output.println("    cmp rax, rdx");
                output.println("    setne al");
                output.println("    movzx rax, al");
                break;
            case BITWISE_AND:
                output.println("    and rax, rdx");
                break;
            case BITWISE_OR:
                output.println("    or rax, rdx");
                break;
            case BITWISE_XOR:
                output.println("    xor rax, rdx");
                break;
            case SHIFT_LEFT:
                output.println("    mov rcx, rdx");
                output.println("    shl rax, cl");
                break;
            case SHIFT_RIGHT:
                output.println("    mov rcx, rdx");
                output.println("    shr rax, cl");
                break;
            case LOGICAL_AND: {
                String falseLabel = generateLabel();
                String endLabel = generateLabel();
                output.println("    test rax, rax");
                output.println("    jz " + falseLabel);
                output.println("    test rdx, rdx");
                output.println("    jz " + falseLabel);
                output.println("    mov rax, 1");
                output.println("    jmp " + endLabel);
                output.println(falseLabel + ":");
                output.println("    xor rax, rax");
                output.println(endLabel + ":");
                break;
            }
            case LOGICAL_OR: {
                String trueLabel = generateLabel();
                String endLabel = generateLabel();
                output.println("    test rax, rax");
                output.println("    jnz " + trueLabel);
                output.println("    test rdx, rdx");
                output.println("    jnz " + trueLabel);
                output.println("    xor rax, rax");
                output.println("    jmp " + endLabel);
                output.println(trueLabel + ":");
                output.println("    mov rax, 1");
                output.println(endLabel + ":");
                break;
            }
        }

        return null;
    }

    @Override
    public Void visit(UnaryExpressionNode node) {
        node.getOperand().accept(this);

        switch (node.getOperator()) {
            case PLUS:
                // No operation needed
                break;
            case MINUS:
                output.println("    neg rax");
                break;
            case NOT:
                output.println("    test rax, rax");
                output.println("    setz al");
                output.println("    movzx rax, al");
                break;
            case BITWISE_NOT:
                output.println("    not rax");
                break;
            case ADDRESS_OF:
                // Already handled in identifier visit
                break;
            case DEREFERENCE:
                output.println("    mov rax, QWORD PTR [rax]");
                break;
        }

        return null;
    }

    @Override
    public Void visit(AssignmentExpressionNode node) {
        // Evaluate right side
        node.getRight().accept(this);
        output.println("    push rax");

        // Get address of left side
        if (node.getLeft() instanceof IdentifierNode) {
            IdentifierNode id = (IdentifierNode) node.getLeft();
            Integer offset = localOffsets.get(id.getName());

            output.println("    pop rax");

            if (offset != null) {
                output.println("    mov QWORD PTR [rbp" +
                        (offset < 0 ? "" : "+") + offset + "], rax");
            } else {
                output.println("    mov QWORD PTR [" + id.getName() + "], rax");
            }
        }

        return null;
    }

    @Override
    public Void visit(FunctionCallNode node) {
        // Save registers
        output.println("    push rdi");
        output.println("    push rsi");
        output.println("    push rdx");
        output.println("    push rcx");
        output.println("    push r8");
        output.println("    push r9");

        // Evaluate arguments in reverse order
        List<ExpressionNode> args = node.getArguments();
        if (args != null) {
            for (int i = args.size() - 1; i >= 0; i--) {
                args.get(i).accept(this);

                if (i < 6) {
                    // First 6 arguments in registers
                    output.println("    mov " + PARAM_REGS[i] + ", rax");
                } else {
                    // Additional arguments on stack
                    output.println("    push rax");
                }
            }
        }

        // Call function
        if (node.getFunction() instanceof IdentifierNode) {
            IdentifierNode func = (IdentifierNode) node.getFunction();
            output.println("    call " + func.getName());
        }

        // Clean up stack arguments
        if (args != null && args.size() > 6) {
            output.println("    add rsp, " + ((args.size() - 6) * 8));
        }

        // Restore registers
        output.println("    pop r9");
        output.println("    pop r8");
        output.println("    pop rcx");
        output.println("    pop rdx");
        output.println("    pop rsi");
        output.println("    pop rdi");

        return null;
    }

    // Helper methods
    private String generateLabel() {
        return ".L" + (labelCount++);
    }

    private String getFunctionName(FunctionDefNode node) {
        FunctionDeclaratorNode funcDecl = getFunctionDeclarator(node.getDeclarator());
        if (funcDecl != null) {
            return getDeclaratorName(funcDecl.getDeclarator());
        }
        return null;
    }

    private FunctionDeclaratorNode getFunctionDeclarator(DeclaratorNode declarator) {
        DirectDeclaratorNode directDecl = declarator.getDirectDeclarator();
        if (directDecl instanceof FunctionDeclaratorNode) {
            return (FunctionDeclaratorNode) directDecl;
        }
        return null;
    }

    private String getDeclaratorName(DeclaratorNode declarator) {
        DirectDeclaratorNode directDecl = declarator.getDirectDeclarator();
        return getDeclaratorName(directDecl);
    }

    private String getDeclaratorName(DirectDeclaratorNode directDecl) {
        if (directDecl instanceof IdentifierDeclaratorNode) {
            return ((IdentifierDeclaratorNode) directDecl).getIdentifier();
        } else if (directDecl instanceof ArrayDeclaratorNode) {
            return getDeclaratorName(((ArrayDeclaratorNode) directDecl).getDeclarator());
        } else if (directDecl instanceof FunctionDeclaratorNode) {
            return getDeclaratorName(((FunctionDeclaratorNode) directDecl).getDeclarator());
        }
        return null;
    }

    private String escapeString(String str) {
        return str.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
