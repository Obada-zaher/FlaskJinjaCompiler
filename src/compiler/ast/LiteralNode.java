package compiler.ast;

public class LiteralNode extends PythonAstNode {
    private final String value;

    public LiteralNode(String value, int lineNumber) {
        super("Literal", lineNumber);
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    protected String getDetails() {
        return "value=" + value;
    }
}
