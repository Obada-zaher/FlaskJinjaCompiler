package compiler.ast;

public class CssBlockNode extends TemplateAstNode {
    public CssBlockNode(int lineNumber) {
        super("CssBlock", lineNumber);
    }
}
