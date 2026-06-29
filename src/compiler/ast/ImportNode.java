package compiler.ast;

public class ImportNode extends PythonAstNode {
    private final String moduleName;
    private final String importedName;

    public ImportNode(String moduleName, String importedName, int lineNumber) {
        super("Import", lineNumber);
        this.moduleName = moduleName;
        this.importedName = importedName;
    }

    public String getModuleName() {
        return moduleName;
    }

    public String getImportedName() {
        return importedName;
    }

    @Override
    protected String getDetails() {
        return "module=" + moduleName + " imported=" + importedName;
    }
}
