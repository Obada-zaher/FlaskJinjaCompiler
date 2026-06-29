package compiler.ast;

public abstract class TemplateAstNode extends ASTNode {
    public TemplateAstNode(String nodeName, int lineNumber) {
        super(nodeName, lineNumber);
    }
}
