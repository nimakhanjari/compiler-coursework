package main.ast.nodes.declaration;

import main.ast.nodes.function.ParameterNode;
import main.visitor.ASTVisitor;
import java.util.List;

/**
 * Function abstract declarator
 */
public class FunctionAbstractDeclaratorNode extends DirectAbstractDeclaratorNode {
    private DirectAbstractDeclaratorNode declarator;
    private List<ParameterNode> parameters;
    private boolean hasVarArgs;

    public FunctionAbstractDeclaratorNode(DirectAbstractDeclaratorNode declarator,
                                          List<ParameterNode> parameters,
                                          boolean hasVarArgs) {
        this.declarator = declarator;
        this.parameters = parameters;
        this.hasVarArgs = hasVarArgs;
    }

    public DirectAbstractDeclaratorNode getDeclarator() {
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
