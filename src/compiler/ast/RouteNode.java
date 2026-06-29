package compiler.ast;

public class RouteNode extends PythonAstNode {
    private final String routePath;
    private String functionName;

    public RouteNode(String routePath, String functionName, int lineNumber) {
        super("Route", lineNumber);
        this.routePath = routePath;
        this.functionName = functionName;
    }

    public String getRoutePath() {
        return routePath;
    }

    public String getFunctionName() {
        return functionName;
    }

    public void setFunctionName(String functionName) {
        this.functionName = functionName;
    }

    @Override
    protected String getDetails() {
        return "path=\"" + routePath + "\" function=" + functionName;
    }
}
