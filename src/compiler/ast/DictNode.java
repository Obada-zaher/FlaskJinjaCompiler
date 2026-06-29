package compiler.ast;

public class DictNode extends PythonAstNode {
    public DictNode(int lineNumber) {
        super("Dict", lineNumber);
    }
}
