package compiler.ast;

public class JinjaForNode extends TemplateAstNode {
    private final String loopVariable;
    private final String collectionName;

    public JinjaForNode(String loopVariable, String collectionName, int lineNumber) {
        super("JinjaFor", lineNumber);
        this.loopVariable = loopVariable;
        this.collectionName = collectionName;
    }

    public String getLoopVariable() {
        return loopVariable;
    }

    public String getCollectionName() {
        return collectionName;
    }

    @Override
    protected String getDetails() {
        return "variable=" + loopVariable + " collection=" + collectionName;
    }
}
