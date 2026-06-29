package compiler.ast;

public abstract class PythonAstNode extends ASTNode {
    public PythonAstNode(String nodeName, int lineNumber) {
        super(nodeName, lineNumber);
    }
}
