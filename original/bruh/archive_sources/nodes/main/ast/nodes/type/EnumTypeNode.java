package main.ast.nodes.type;

import main.ast.nodes.expression.ExpressionNode;
import main.visitor.ASTVisitor;
import java.util.List;
import java.util.Map;

/**
 * Enum type node
 */
public class EnumTypeNode extends TypeNode {
    private String tag;
    private List<EnumeratorNode> enumerators;

    public static class EnumeratorNode {
        private String name;
        private ExpressionNode value;

        public EnumeratorNode(String name, ExpressionNode value) {
            this.name = name;
            this.value = value;
        }

        public String getName() {
            return name;
        }

        public ExpressionNode getValue() {
            return value;
        }
    }

    public EnumTypeNode(String tag, List<EnumeratorNode> enumerators) {
        this.tag = tag;
        this.enumerators = enumerators;
    }

    public String getTag() {
        return tag;
    }

    public List<EnumeratorNode> getEnumerators() {
        return enumerators;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
