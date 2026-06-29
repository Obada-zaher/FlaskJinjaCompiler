package compiler.ast;

public class PythonProgramNode extends PythonAstNode {
    public PythonProgramNode(int lineNumber) {
        super("PythonProgram", lineNumber);
    }
}
