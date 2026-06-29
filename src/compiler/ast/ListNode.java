package compiler.ast;

public class ListNode extends PythonAstNode {
    public ListNode(int lineNumber) {
        super("List", lineNumber);
    }
}
