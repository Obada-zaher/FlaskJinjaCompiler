package compiler.semantic;

import compiler.ast.ASTNode;
import compiler.ast.AssignmentNode;
import compiler.ast.DictNode;
import compiler.ast.JinjaForNode;
import compiler.ast.KeyValueNode;
import compiler.ast.ListNode;
import compiler.symboltable.Scope;
import compiler.symboltable.Symbol;
import compiler.symboltable.SymbolKind;
import compiler.symboltable.SymbolTable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class SemanticAnalyzer {
    private final List<SemanticError> errors;
    private final Set<String> errorKeys;
    private SymbolTable symbolTable;
    private ASTNode pythonRoot;
    private ASTNode templateRoot;
    private List<Symbol> allSymbols;
    private Map<String, Set<String>> collectionFields;
    private Map<String, String> loopCollections;

    public SemanticAnalyzer() {
        this.errors = new ArrayList<>();
        this.errorKeys = new HashSet<>();
    }

    public List<SemanticError> analyze(ASTNode pythonRoot, ASTNode templateRoot, SymbolTable symbolTable) {
        this.errors.clear();
        this.errorKeys.clear();
        this.pythonRoot = pythonRoot;
        this.templateRoot = templateRoot;
        this.symbolTable = symbolTable;
        this.allSymbols = collectSymbols(symbolTable.getGlobalScope());
        this.collectionFields = collectCollectionFields(pythonRoot);
        this.loopCollections = collectLoopCollections(templateRoot);

        checkDuplicateRoutes();
        checkDuplicateFunctions();
        checkRenderTemplateDataReferences();
        checkJinjaLoopCollections();
        checkJinjaVariableReferences();
        checkHtmlClassHasCssSelector();
        checkHtmlIdHasCssSelector();
        checkUnusedCssSelectors();
        checkTemplateExistsOrIsUsed();

        return new ArrayList<>(errors);
    }

    public boolean hasErrors() {
        return !errors.isEmpty();
    }

    public void printErrors() {
        for (SemanticError error : errors) {
            error.print();
            System.out.println();
        }
    }

    private void checkDuplicateRoutes() {
        checkDuplicates(SymbolKind.ROUTE, "Duplicate route path", "Route path \"%s\" is declared more than once.",
                "Use a unique route path for each Flask route.");
    }

    private void checkDuplicateFunctions() {
        checkDuplicates(SymbolKind.FUNCTION, "Duplicate function", "Function \"%s\" is declared more than once.",
                "Rename one of the functions so every function name is unique.");
    }

    private void checkRenderTemplateDataReferences() {
        Set<String> definedVariables = namesOf(SymbolKind.VARIABLE);

        for (Symbol symbol : symbolsOf(SymbolKind.VARIABLE_REFERENCE)) {
            if (!definedVariables.contains(symbol.getName())) {
                addError(
                        symbol.getLineNumber(),
                        "Undefined variable passed to template",
                        "Undefined variable \"" + symbol.getName() + "\" is passed to render_template.",
                        "Define \"" + symbol.getName() + "\" before passing it to the template, or pass an existing variable."
                );
            }
        }
    }

    private void checkJinjaLoopCollections() {
        Set<String> definedVariables = namesOf(SymbolKind.VARIABLE);
        Set<String> templateVariables = namesOf(SymbolKind.VARIABLE_REFERENCE);

        for (Symbol symbol : symbolsOf(SymbolKind.JINJA_LOOP_VARIABLE)) {
            String collectionName = symbol.getValue();
            if (!definedVariables.contains(collectionName) && !templateVariables.contains(collectionName)) {
                addError(
                        symbol.getLineNumber(),
                        "Undefined Jinja loop collection",
                        "Jinja loop variable \"" + symbol.getName() + "\" iterates over undefined collection \"" + collectionName + "\".",
                        "Use a Python variable or template argument that exists, such as products."
                );
            }
        }
    }

    private void checkJinjaVariableReferences() {
        Set<String> definedVariables = namesOf(SymbolKind.VARIABLE);
        Set<String> templateVariables = namesOf(SymbolKind.VARIABLE_REFERENCE);
        Set<String> loopVariables = namesOf(SymbolKind.JINJA_LOOP_VARIABLE);

        for (Symbol symbol : symbolsOf(SymbolKind.JINJA_VARIABLE_REFERENCE)) {
            String expression = symbol.getName();
            String baseName = baseName(expression);

            if (!loopVariables.contains(baseName) && !templateVariables.contains(baseName) && !definedVariables.contains(baseName)) {
                addError(
                        symbol.getLineNumber(),
                        "Undefined Jinja variable base",
                        "Jinja expression \"" + expression + "\" uses undefined base variable \"" + baseName + "\".",
                        "Use a loop variable or a value passed through render_template."
                );
                continue;
            }

            String fieldName = fieldName(expression);
            if (!fieldName.isEmpty() && loopCollections.containsKey(baseName)) {
                String collectionName = loopCollections.get(baseName);
                Set<String> fields = collectionFields.get(collectionName);
                if (fields != null && !fields.contains(fieldName)) {
                    addError(
                            symbol.getLineNumber(),
                            "Undefined Jinja field",
                            "Field \"" + fieldName + "\" does not exist in items of \"" + collectionName + "\".",
                            "Use an existing field such as " + String.join(", ", fields) + ", or add \"" + fieldName + "\" to the data."
                    );
                }
            }
        }
    }

    private void checkHtmlClassHasCssSelector() {
        Set<String> cssSelectors = namesOf(SymbolKind.CSS_SELECTOR);

        for (Symbol symbol : symbolsOf(SymbolKind.HTML_CLASS_REFERENCE)) {
            String expectedSelector = "." + symbol.getName();
            if (!cssSelectors.contains(expectedSelector)) {
                addError(
                        symbol.getLineNumber(),
                        "Missing CSS class selector",
                        "HTML class \"" + symbol.getName() + "\" has no matching CSS selector \"" + expectedSelector + "\".",
                        "Add CSS rule \"" + expectedSelector + " { ... }\" or change the class name."
                );
            }
        }
    }

    private void checkHtmlIdHasCssSelector() {
        Set<String> cssSelectors = namesOf(SymbolKind.CSS_SELECTOR);

        for (Symbol symbol : symbolsOf(SymbolKind.HTML_ID_REFERENCE)) {
            String expectedSelector = "#" + symbol.getName();
            if (!cssSelectors.contains(expectedSelector)) {
                addError(
                        symbol.getLineNumber(),
                        "Missing CSS id selector",
                        "HTML id \"" + symbol.getName() + "\" has no matching CSS selector \"" + expectedSelector + "\".",
                        "Add CSS rule \"" + expectedSelector + " { ... }\" or change the id value."
                );
            }
        }
    }

    private void checkUnusedCssSelectors() {
        Set<String> htmlClasses = namesOf(SymbolKind.HTML_CLASS_REFERENCE);
        Set<String> htmlIds = namesOf(SymbolKind.HTML_ID_REFERENCE);

        for (Symbol symbol : symbolsOf(SymbolKind.CSS_SELECTOR)) {
            String selector = symbol.getName();
            if (selector.startsWith(".") && !htmlClasses.contains(selector.substring(1))) {
                addError(
                        symbol.getLineNumber(),
                        "Unused CSS selector",
                        "CSS selector \"" + selector + "\" is defined but no matching HTML class uses it.",
                        "Use class=\"" + selector.substring(1) + "\" in HTML or remove the unused CSS rule."
                );
            } else if (selector.startsWith("#") && !htmlIds.contains(selector.substring(1))) {
                addError(
                        symbol.getLineNumber(),
                        "Unused CSS selector",
                        "CSS selector \"" + selector + "\" is defined but no matching HTML id uses it.",
                        "Use id=\"" + selector.substring(1) + "\" in HTML or remove the unused CSS rule."
                );
            }
        }
    }

    private void checkTemplateExistsOrIsUsed() {
        for (Symbol symbol : symbolsOf(SymbolKind.TEMPLATE)) {
            if (!symbol.getName().endsWith(".html")) {
                addError(
                        symbol.getLineNumber(),
                        "Invalid template name",
                        "Template name \"" + symbol.getName() + "\" should usually end with .html.",
                        "Use a template file name such as \"" + symbol.getName() + ".html\"."
                );
            }
        }
    }

    private void checkDuplicates(SymbolKind kind, String errorType, String messageFormat, String suggestion) {
        Map<String, List<Symbol>> groupedSymbols = new LinkedHashMap<>();
        for (Symbol symbol : symbolsOf(kind)) {
            groupedSymbols.computeIfAbsent(symbol.getName(), name -> new ArrayList<>()).add(symbol);
        }

        for (Map.Entry<String, List<Symbol>> entry : groupedSymbols.entrySet()) {
            if (entry.getValue().size() > 1) {
                Symbol duplicate = entry.getValue().get(1);
                addError(duplicate.getLineNumber(), errorType, String.format(messageFormat, entry.getKey()), suggestion);
            }
        }
    }

    private List<Symbol> collectSymbols(Scope scope) {
        List<Symbol> symbols = new ArrayList<>();
        collectSymbols(scope, symbols);
        return symbols;
    }

    private void collectSymbols(Scope scope, List<Symbol> symbols) {
        if (scope == null) {
            return;
        }

        symbols.addAll(scope.getSymbols());
        for (Scope child : scope.getChildren()) {
            collectSymbols(child, symbols);
        }
    }

    private List<Symbol> symbolsOf(SymbolKind kind) {
        List<Symbol> result = new ArrayList<>();
        for (Symbol symbol : allSymbols) {
            if (symbol.getKind() == kind) {
                result.add(symbol);
            }
        }
        return result;
    }

    private Set<String> namesOf(SymbolKind kind) {
        Set<String> names = new HashSet<>();
        for (Symbol symbol : symbolsOf(kind)) {
            names.add(symbol.getName());
        }
        return names;
    }

    private Map<String, Set<String>> collectCollectionFields(ASTNode root) {
        Map<String, Set<String>> fieldsByCollection = new HashMap<>();
        collectCollectionFields(root, fieldsByCollection);
        return fieldsByCollection;
    }

    private void collectCollectionFields(ASTNode node, Map<String, Set<String>> fieldsByCollection) {
        if (node == null) {
            return;
        }

        if (node instanceof AssignmentNode) {
            AssignmentNode assignmentNode = (AssignmentNode) node;
            Set<String> fields = fieldsFromAssignment(assignmentNode);
            if (!fields.isEmpty()) {
                fieldsByCollection.put(assignmentNode.getVariableName(), fields);
            }
        }

        for (ASTNode child : node.getChildren()) {
            collectCollectionFields(child, fieldsByCollection);
        }
    }

    private Set<String> fieldsFromAssignment(AssignmentNode assignmentNode) {
        Set<String> fields = new HashSet<>();
        for (ASTNode child : assignmentNode.getChildren()) {
            if (child instanceof ListNode) {
                collectFieldsFromList(child, fields);
            }
        }
        return fields;
    }

    private void collectFieldsFromList(ASTNode node, Set<String> fields) {
        if (node instanceof DictNode) {
            for (ASTNode child : node.getChildren()) {
                if (child instanceof KeyValueNode) {
                    fields.add(((KeyValueNode) child).getKeyName());
                }
            }
        }

        for (ASTNode child : node.getChildren()) {
            collectFieldsFromList(child, fields);
        }
    }

    private Map<String, String> collectLoopCollections(ASTNode root) {
        Map<String, String> loops = new HashMap<>();
        collectLoopCollections(root, loops);
        return loops;
    }

    private void collectLoopCollections(ASTNode node, Map<String, String> loops) {
        if (node == null) {
            return;
        }

        if (node instanceof JinjaForNode) {
            JinjaForNode jinjaForNode = (JinjaForNode) node;
            loops.put(jinjaForNode.getLoopVariable(), jinjaForNode.getCollectionName());
        }

        for (ASTNode child : node.getChildren()) {
            collectLoopCollections(child, loops);
        }
    }

    private String baseName(String expression) {
        if (expression == null) {
            return "";
        }

        int dotIndex = expression.indexOf('.');
        return dotIndex < 0 ? expression : expression.substring(0, dotIndex);
    }

    private String fieldName(String expression) {
        if (expression == null) {
            return "";
        }

        int dotIndex = expression.indexOf('.');
        if (dotIndex < 0 || dotIndex == expression.length() - 1) {
            return "";
        }
        return expression.substring(dotIndex + 1);
    }

    private void addError(int lineNumber, String errorType, String message, String suggestion) {
        String key = lineNumber + "|" + errorType + "|" + message;
        if (errorKeys.add(key)) {
            errors.add(new SemanticError(lineNumber, errorType, message, suggestion));
        }
    }
}
