package compiler.ast;

public class CssRuleNode extends TemplateAstNode {
    private final String selector;

    public CssRuleNode(String selector, int lineNumber) {
        super("CssRule", lineNumber);
        this.selector = selector;
    }

    public String getSelector() {
        return selector;
    }

    @Override
    protected String getDetails() {
        return "selector=" + selector;
    }
}
