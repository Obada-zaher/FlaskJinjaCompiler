package compiler.ast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class ASTNode {
    protected String nodeName;
    protected int lineNumber;
    protected List<ASTNode> children;

    public ASTNode(String nodeName, int lineNumber) {
        this.nodeName = nodeName;
        this.lineNumber = lineNumber;
        this.children = new ArrayList<>();
    }

    public void addChild(ASTNode child) {
        if (child != null) {
            children.add(child);
        }
    }

    public List<ASTNode> getChildren() {
        return Collections.unmodifiableList(children);
    }

    public String getNodeName() {
        return nodeName;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    public void printNode() {
        System.out.println(getDisplayText());
    }

    public void printTree() {
        printTree("", true);
    }

    protected void printTree(String indent, boolean isLast) {
        String connector = isLast ? "└── " : "├── ";
        System.out.println(indent + connector + getDisplayText());

        String childIndent = indent + (isLast ? "    " : "│   ");
        for (int i = 0; i < children.size(); i++) {
            children.get(i).printTree(childIndent, i == children.size() - 1);
        }
    }

    protected String getDisplayText() {
        String details = getDetails();
        String text = getClass().getSimpleName() + " [line " + lineNumber + "]";
        return details.isEmpty() ? text : text + " " + details;
    }

    protected String getDetails() {
        return "";
    }
}
