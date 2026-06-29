package compiler.ast;

public class HtmlElementNode extends TemplateAstNode {
    private final String tagName;

    public HtmlElementNode(String tagName, int lineNumber) {
        super("HtmlElement", lineNumber);
        this.tagName = tagName;
    }

    public String getTagName() {
        return tagName;
    }

    @Override
    protected String getDetails() {
        return "tag=" + tagName;
    }
}
