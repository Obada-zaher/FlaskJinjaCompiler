package compiler.ast;

public class JinjaIfNode extends TemplateAstNode {
    private final String conditionText;

    public JinjaIfNode(String conditionText, int lineNumber) {
        super("JinjaIf", lineNumber);
        this.conditionText = conditionText;
    }

    public String getConditionText() {
        return conditionText;
    }

    @Override
    protected String getDetails() {
        return "condition=" + conditionText;
    }
}
