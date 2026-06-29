package compiler.ast;

public class HtmlAttributeNode extends TemplateAstNode {
    private final String attributeName;
    private final String attributeValue;

    public HtmlAttributeNode(String attributeName, String attributeValue, int lineNumber) {
        super("HtmlAttribute", lineNumber);
        this.attributeName = attributeName;
        this.attributeValue = attributeValue;
    }

    public String getAttributeName() {
        return attributeName;
    }

    public String getAttributeValue() {
        return attributeValue;
    }

    @Override
    protected String getDetails() {
        return "name=" + attributeName + " value=\"" + attributeValue + "\"";
    }
}
