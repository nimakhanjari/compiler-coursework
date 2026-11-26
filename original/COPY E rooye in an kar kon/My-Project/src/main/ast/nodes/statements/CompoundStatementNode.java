package main.ast.nodes.statements;

import main.ast.nodes.ASTNode;
import main.visitor.IVisitor;
import java.util.List;

public class CompoundStatementNode extends ASTNode {
    private List<ASTNode> statements;

    public CompoundStatementNode(int line, int column, List<ASTNode> statements) {
        super(line, column);
        this.statements = statements;
    }

    public List<ASTNode> getStatements() { return statements; }
    public void setStatements(List<ASTNode> statements) { this.statements = statements; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
