package compiler.symboltable;

public class SymbolTable {
    private final Scope globalScope;
    private Scope currentScope;

    public SymbolTable() {
        this.globalScope = new Scope("global", null);
        this.currentScope = globalScope;
    }

    public void enterScope(String scopeName) {
        Scope child = new Scope(scopeName, currentScope);
        currentScope.addChild(child);
        currentScope = child;
    }

    public void exitScope() {
        if (currentScope.getParent() != null) {
            currentScope = currentScope.getParent();
        }
    }

    public void define(String name, SymbolKind kind, String type, String value, int lineNumber) {
        currentScope.define(new Symbol(name, kind, type, value, lineNumber, currentScope.getScopeName()));
    }

    public Symbol lookup(String name) {
        return currentScope.lookup(name);
    }

    public boolean exists(String name) {
        return currentScope.exists(name);
    }

    public Scope getGlobalScope() {
        return globalScope;
    }

    public void print() {
        System.out.println("# Symbol Table");
        System.out.println();
        globalScope.printScope();
    }
}
