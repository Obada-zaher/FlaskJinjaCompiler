package compiler.ast;

public class AssignmentNode extends PythonAstNode {
    private final String variableName;

    public AssignmentNode(String variableName, int lineNumber) {
        super("Assignment", lineNumber);
        this.variableName = variableName;
    }

    public String getVariableName() {
        return variableName;
    }

    @Override
    protected String getDetails() {
        return "variable=" + variableName;
    }
}
