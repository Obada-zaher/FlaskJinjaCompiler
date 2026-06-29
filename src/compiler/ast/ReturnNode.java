package compiler.ast;

public class ReturnNode extends PythonAstNode {
    public ReturnNode(int lineNumber) {
        super("Return", lineNumber);
    }
}
