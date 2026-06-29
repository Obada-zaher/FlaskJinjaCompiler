package compiler.ast;

public class FunctionCallNode extends PythonAstNode {
    private final String functionName;

    public FunctionCallNode(String functionName, int lineNumber) {
        super("FunctionCall", lineNumber);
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
