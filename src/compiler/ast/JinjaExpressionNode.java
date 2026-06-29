package compiler.ast;

public class JinjaExpressionNode extends TemplateAstNode {
    private final String expressionText;

    public JinjaExpressionNode(String expressionText, int lineNumber) {
        super("JinjaExpression", lineNumber);
        this.expressionText = expressionText;
    }

    public String getExpressionText() {
        return expressionText;
    }

    @Override
    protected String getDetails() {
        return "expression=" + expressionText;
    }
}
