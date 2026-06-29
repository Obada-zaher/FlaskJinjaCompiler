package compiler.symboltable;

public class Symbol {
    private final String name;
    private final SymbolKind kind;
    private final String type;
    private final String value;
    private final int lineNumber;
    private final String scopeName;

    public Symbol(String name, SymbolKind kind, String type, String value, int lineNumber, String scopeName) {
        this.name = name;
        this.kind = kind;
        this.type = type;
        this.value = value;
        this.lineNumber = lineNumber;
        this.scopeName = scopeName;
    }

    public String getName() {
        return name;
    }

    public SymbolKind getKind() {
        return kind;
    }

    public String getType() {
        return type;
    }

    public String getValue() {
        return value;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    public String getScopeName() {
        return scopeName;
    }

    public void printSymbol() {
        System.out.println(toString());
    }

    public String toTableRow(int index) {
        return String.format("| %-3d | %-24s | %-26s | %-20s | %-28s | %-5d |",
                index,
                truncate(name, 24),
                truncate(kind == null ? "" : kind.name(), 26),
                truncate(type, 20),
                truncate(value, 28),
                lineNumber
        );
    }

    @Override
    public String toString() {
        return "Symbol{name='" + safe(name)
                + "', kind=" + kind
                + ", type='" + safe(type)
                + "', value='" + safe(value)
                + "', line=" + lineNumber
                + ", scope='" + safe(scopeName)
                + "'}";
    }

    private String safe(String text) {
        return text == null ? "" : text;
    }

    private String truncate(String text, int maxLength) {
        String safeText = safe(text);
        if (safeText.length() <= maxLength) {
            return safeText;
        }
        if (maxLength <= 3) {
            return safeText.substring(0, maxLength);
        }
        return safeText.substring(0, maxLength - 3) + "...";
    }
}
