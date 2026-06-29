package compiler.ast;

public class FunctionNode extends PythonAstNode {
    private final String functionName;

    public FunctionNode(String functionName, int lineNumber) {
        super("Function", lineNumber);
        this.functionName = functionName;
    }

    public String getFunctionName() {
        return functionName;
    }

    @Override
    protected String getDetails() {
        return "name=" + functionName;
    }
}
