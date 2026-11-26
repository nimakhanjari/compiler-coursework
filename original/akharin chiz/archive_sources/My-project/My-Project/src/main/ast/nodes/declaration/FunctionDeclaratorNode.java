package main.ast.nodes.declaration;

import main.ast.nodes.function.ParameterNode;
import main.visitor.ASTVisitor;
import java.util.List;

/**
 * Function declarator in declarations
 * Renamed from FunctionDeclaratorNode to avoid conflicts
 */
public class FunctionDeclaratorNode extends DirectDeclaratorNode {
    private DirectDeclaratorNode declarator;
    private List<ParameterNode> parameters;
    private boolean hasVarArgs;

    public FunctionDeclaratorNode(DirectDeclaratorNode declarator,
                                  List<ParameterNode> parameters,
                                  boolean hasVarArgs) {
        this.declarator = declarator;
        this.parameters = parameters;
        this.hasVarArgs = hasVarArgs;
    }

    public DirectDeclaratorNode getDeclarator() {
        return declarator;
    }

    public List<ParameterNode> getParameters() {
        return parameters;
    }

    public boolean hasVarArgs() {
        return hasVarArgs;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
