package compiler.ast;

public class VariableNode extends PythonAstNode {
    private final String variableName;

    public VariableNode(String variableName, int lineNumber) {
        super("Variable", lineNumber);
        this.variableName = variableName;
    }

    public String getVariableName() {
        return variableName;
    }

    @Override
    protected String getDetails() {
        return "name=" + variableName;
    }
}
