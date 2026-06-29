package compiler.semantic;

public class SemanticError {
    private final int lineNumber;
    private final String errorType;
    private final String message;
    private final String suggestion;

    public SemanticError(int lineNumber, String errorType, String message, String suggestion) {
        this.lineNumber = lineNumber;
        this.errorType = errorType;
        this.message = message;
        this.suggestion = suggestion;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    public String getErrorType() {
        return errorType;
    }

    public String getMessage() {
        return message;
    }

    public String getSuggestion() {
        return suggestion;
    }

    public void print() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "[Semantic Error] line " + lineNumber + " | " + errorType + System.lineSeparator()
                + "Message: " + safe(message) + System.lineSeparator()
                + "Suggestion: " + safe(suggestion);
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }
}
