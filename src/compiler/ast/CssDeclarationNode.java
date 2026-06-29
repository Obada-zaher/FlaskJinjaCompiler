package compiler.ast;

public class CssDeclarationNode extends TemplateAstNode {
    private final String propertyName;
    private final String propertyValue;

    public CssDeclarationNode(String propertyName, String propertyValue, int lineNumber) {
        super("CssDeclaration", lineNumber);
        this.propertyName = propertyName;
        this.propertyValue = propertyValue;
    }

    public String getPropertyName() {
        return propertyName;
    }

    public String getPropertyValue() {
        return propertyValue;
    }

    @Override
    protected String getDetails() {
        return "property=" + propertyName + " value=" + propertyValue;
    }
}
