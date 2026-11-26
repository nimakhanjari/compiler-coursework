package main.ast.nodes.declaration;

import main.ast.nodes.BlockItemNode;
import main.ast.nodes.ExternalDeclarationNode;
import main.visitor.ASTVisitor;
import java.util.List;

/**
 * Declaration node
 */
public class DeclarationNode extends ExternalDeclarationNode {
    private List<DeclarationSpecifierNode> specifiers;
    private List<InitDeclaratorNode> initDeclarators;

    public DeclarationNode(List<DeclarationSpecifierNode> specifiers,
                           List<InitDeclaratorNode> initDeclarators) {
        this.specifiers = specifiers;
        this.initDeclarators = initDeclarators;
    }

    public List<DeclarationSpecifierNode> getSpecifiers() {
        return specifiers;
    }

    public List<InitDeclaratorNode> getInitDeclarators() {
        return initDeclarators;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void print(int indent) {
        super.print(indent);
        for (DeclarationSpecifierNode spec : specifiers) {
            spec.print(indent + 1);
        }
        if (initDeclarators != null) {
            for (InitDeclaratorNode initDecl : initDeclarators) {
                initDecl.print(indent + 1);
            }
        }
    }
}
