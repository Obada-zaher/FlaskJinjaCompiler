package compiler.ast;

public class KeyValueNode extends PythonAstNode {
    private final String keyName;

    public KeyValueNode(String keyName, int lineNumber) {
        super("KeyValue", lineNumber);
        this.keyName = keyName;
    }

    public String getKeyName() {
        return keyName;
    }

    @Override
    protected String getDetails() {
        return "key=" + keyName;
    }
}
