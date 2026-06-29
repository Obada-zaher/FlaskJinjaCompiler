package compiler.ast;

public class HtmlTextNode extends TemplateAstNode {
    private final String text;

    public HtmlTextNode(String text, int lineNumber) {
        super("HtmlText", lineNumber);
        this.text = text;
    }

    public String getText() {
        return text;
    }

    @Override
    protected String getDetails() {
        return "text=\"" + text + "\"";
    }
}
