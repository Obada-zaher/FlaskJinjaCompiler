package compiler.ast;

public class FlaskAppNode extends PythonAstNode {
    private final String appName;
    private final String constructorArgument;

    public FlaskAppNode(String appName, String constructorArgument, int lineNumber) {
        super("FlaskApp", lineNumber);
        this.appName = appName;
        this.constructorArgument = constructorArgument;
    }

    public String getAppName() {
        return appName;
    }

    public String getConstructorArgument() {
        return constructorArgument;
    }

    @Override
    protected String getDetails() {
        return "name=" + appName + " argument=" + constructorArgument;
    }
}
