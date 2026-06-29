package compiler.symboltable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Scope {
    private final String scopeName;
    private final Scope parent;
    private final Map<String, Symbol> symbols;
    private final List<Scope> children;

    public Scope(String scopeName, Scope parent) {
        this.scopeName = scopeName;
        this.parent = parent;
        this.symbols = new LinkedHashMap<>();
        this.children = new ArrayList<>();
    }

    public String getScopeName() {
        return scopeName;
    }

    public Scope getParent() {
        return parent;
    }

    public List<Symbol> getSymbols() {
        return Collections.unmodifiableList(new ArrayList<>(symbols.values()));
    }

    public List<Scope> getChildren() {
        return Collections.unmodifiableList(children);
    }

    public void define(Symbol symbol) {
        if (symbol == null || symbol.getName() == null || symbol.getName().isEmpty()) {
            return;
        }

        symbols.put(uniqueKey(symbol.getName()), symbol);
    }

    public Symbol lookupLocal(String name) {
        Symbol directMatch = symbols.get(name);
        if (directMatch != null) {
            return directMatch;
        }

        for (Symbol symbol : symbols.values()) {
            if (symbol.getName().equals(name)) {
                return symbol;
            }
        }
        return null;
    }

    public Symbol lookup(String name) {
        Symbol symbol = lookupLocal(name);
        if (symbol != null) {
            return symbol;
        }
        return parent == null ? null : parent.lookup(name);
    }

    public boolean existsLocal(String name) {
        return lookupLocal(name) != null;
    }

    public boolean exists(String name) {
        return lookup(name) != null;
    }

    public void addChild(Scope child) {
        if (child != null) {
            children.add(child);
        }
    }

    public void printScope() {
        printScope("");
    }

    public void printScope(String indent) {
        System.out.println(indent + "## Scope: " + safe(scopeName));
        System.out.println();
        System.out.println(indent + "| #   | Name                     | Kind                       | Type                 | Value                        | Line  |");
        System.out.println(indent + "|-----|--------------------------|----------------------------|----------------------|------------------------------|-------|");

        int index = 1;
        for (Symbol symbol : getSymbols()) {
            System.out.println(indent + symbol.toTableRow(index));
            index++;
        }

        if (symbols.isEmpty()) {
            System.out.println(indent + "| -   | <empty>                  |                            |                      |                              |       |");
        }

        System.out.println();

        for (Scope child : children) {
            child.printScope(indent);
        }
    }

    private String uniqueKey(String name) {
        if (!symbols.containsKey(name)) {
            return name;
        }

        int index = 2;
        String candidate = name + "#" + index;
        while (symbols.containsKey(candidate)) {
            index++;
            candidate = name + "#" + index;
        }
        return candidate;
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }

    private String truncate(String value, int maxLength) {
        String safeValue = safe(value);
        if (safeValue.length() <= maxLength) {
            return safeValue;
        }
        if (maxLength <= 3) {
            return safeValue.substring(0, maxLength);
        }
        return safeValue.substring(0, maxLength - 3) + "...";
    }
}
