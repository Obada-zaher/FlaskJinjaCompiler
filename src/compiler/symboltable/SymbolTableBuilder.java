package compiler.symboltable;

import compiler.ast.ASTNode;
import compiler.ast.AssignmentNode;
import compiler.ast.CssDeclarationNode;
import compiler.ast.CssRuleNode;
import compiler.ast.FlaskAppNode;
import compiler.ast.FunctionCallNode;
import compiler.ast.FunctionNode;
import compiler.ast.HtmlAttributeNode;
import compiler.ast.HtmlElementNode;
import compiler.ast.ImportNode;
import compiler.ast.JinjaExpressionNode;
import compiler.ast.JinjaForNode;
import compiler.ast.LiteralNode;
import compiler.ast.RouteNode;
import compiler.ast.VariableNode;

public class SymbolTableBuilder {
    private final SymbolTable symbolTable;
    private RouteNode pendingRoute;
    private String currentHtmlTag;

    public SymbolTableBuilder() {
        this.symbolTable = new SymbolTable();
    }

    public SymbolTable build(ASTNode pythonRoot, ASTNode templateRoot) {
        visitPythonRoot(pythonRoot);
        visit(templateRoot);
        return symbolTable;
    }

    private void visit(ASTNode node) {
        if (node == null) {
            return;
        }

        if (node instanceof ImportNode) {
            visitImportNode((ImportNode) node);
            return;
        }
        if (node instanceof FlaskAppNode) {
            visitFlaskAppNode((FlaskAppNode) node);
            return;
        }
        if (node instanceof RouteNode) {
            visitRouteNode((RouteNode) node);
            return;
        }
        if (node instanceof FunctionNode) {
            visitFunctionNode((FunctionNode) node);
            return;
        }
        if (node instanceof AssignmentNode) {
            visitAssignmentNode((AssignmentNode) node);
            return;
        }
        if (node instanceof FunctionCallNode) {
            visitFunctionCallNode((FunctionCallNode) node);
            return;
        }
        if (node instanceof HtmlElementNode) {
            visitHtmlElementNode((HtmlElementNode) node);
            return;
        }
        if (node instanceof HtmlAttributeNode) {
            visitHtmlAttributeNode((HtmlAttributeNode) node);
            return;
        }
        if (node instanceof JinjaForNode) {
            visitJinjaForNode((JinjaForNode) node);
            return;
        }
        if (node instanceof JinjaExpressionNode) {
            visitJinjaExpressionNode((JinjaExpressionNode) node);
            return;
        }
        if (node instanceof CssRuleNode) {
            visitCssRuleNode((CssRuleNode) node);
            return;
        }
        if (node instanceof CssDeclarationNode) {
            visitCssDeclarationNode((CssDeclarationNode) node);
            return;
        }

        visitChildren(node);
    }

    private void visitImportNode(ImportNode node) {
        symbolTable.define(node.getImportedName(), SymbolKind.IMPORT, "module", node.getModuleName(), node.getLineNumber());
        visitChildren(node);
    }

    private void visitFlaskAppNode(FlaskAppNode node) {
        symbolTable.define(node.getAppName(), SymbolKind.FLASK_APP, "Flask", node.getConstructorArgument(), node.getLineNumber());
        visitChildren(node);
    }

    private void visitRouteNode(RouteNode node) {
        pendingRoute = node;
        visitChildren(node);
    }

    private void visitFunctionNode(FunctionNode node) {
        String routePath = "";
        if (pendingRoute != null) {
            routePath = pendingRoute.getRoutePath();
            symbolTable.define(routePath, SymbolKind.ROUTE, "route", node.getFunctionName(), pendingRoute.getLineNumber());
            pendingRoute = null;
        }

        String functionValue = routePath.isEmpty() ? "" : "route=" + routePath;
        symbolTable.define(node.getFunctionName(), SymbolKind.FUNCTION, "function", functionValue, node.getLineNumber());
        symbolTable.enterScope("function:" + node.getFunctionName());
        visitChildren(node);
        symbolTable.exitScope();
    }

    private void visitAssignmentNode(AssignmentNode node) {
        symbolTable.define(node.getVariableName(), SymbolKind.VARIABLE, "variable", firstChildName(node), node.getLineNumber());
        visitChildren(node);
    }

    private void visitFunctionCallNode(FunctionCallNode node) {
        if ("render_template".equals(node.getFunctionName())) {
            String templateName = findFirstLiteralValue(node);
            if (templateName != null && !templateName.isEmpty()) {
                symbolTable.define(templateName, SymbolKind.TEMPLATE, "template", node.getFunctionName(), node.getLineNumber());
            }

            defineTemplateArgumentReferences(node);
        }
        visitChildren(node);
    }

    private void visitHtmlElementNode(HtmlElementNode node) {
        String previousHtmlTag = currentHtmlTag;
        currentHtmlTag = node.getTagName();

        if (hasClassOrIdAttribute(node)) {
            symbolTable.define(node.getTagName(), SymbolKind.HTML_ELEMENT, "html element", "has id/class", node.getLineNumber());
        }

        visitChildren(node);
        currentHtmlTag = previousHtmlTag;
    }

    private void visitHtmlAttributeNode(HtmlAttributeNode node) {
        if ("class".equals(node.getAttributeName())) {
            symbolTable.define(
                    node.getAttributeValue(),
                    SymbolKind.HTML_CLASS_REFERENCE,
                    "class",
                    "used_by=" + safe(currentHtmlTag),
                    node.getLineNumber()
            );
        } else if ("id".equals(node.getAttributeName())) {
            symbolTable.define(
                    node.getAttributeValue(),
                    SymbolKind.HTML_ID_REFERENCE,
                    "id",
                    "used_by=" + safe(currentHtmlTag),
                    node.getLineNumber()
            );
        }
        visitChildren(node);
    }

    private void visitJinjaForNode(JinjaForNode node) {
        symbolTable.enterScope("jinja-for:" + node.getLoopVariable());
        symbolTable.define(node.getLoopVariable(), SymbolKind.JINJA_LOOP_VARIABLE, "loop variable", node.getCollectionName(), node.getLineNumber());
        visitChildren(node);
        symbolTable.exitScope();
    }

    private void visitJinjaExpressionNode(JinjaExpressionNode node) {
        symbolTable.define(
                node.getExpressionText(),
                SymbolKind.JINJA_VARIABLE_REFERENCE,
                jinjaReferenceType(node.getExpressionText()),
                jinjaReferenceValue(node.getExpressionText()),
                node.getLineNumber()
        );
        visitChildren(node);
    }

    private void visitCssRuleNode(CssRuleNode node) {
        symbolTable.define(
                node.getSelector(),
                SymbolKind.CSS_SELECTOR,
                cssSelectorType(node.getSelector()),
                cssSelectorValue(node.getSelector()),
                node.getLineNumber()
        );
        visitChildren(node);
    }

    private void visitCssDeclarationNode(CssDeclarationNode node) {
        symbolTable.define(node.getPropertyName(), SymbolKind.CSS_PROPERTY, "css property", node.getPropertyValue(), node.getLineNumber());
        visitChildren(node);
    }

    private void visitChildren(ASTNode node) {
        for (ASTNode child : node.getChildren()) {
            visit(child);
        }
    }

    private void visitPythonRoot(ASTNode pythonRoot) {
        if (pythonRoot == null) {
            return;
        }

        pendingRoute = null;
        boolean insideFunctionScope = false;
        for (ASTNode child : pythonRoot.getChildren()) {
            if (child instanceof RouteNode) {
                if (insideFunctionScope) {
                    symbolTable.exitScope();
                    insideFunctionScope = false;
                }
                visitRouteNode((RouteNode) child);
            } else if (child instanceof FunctionNode) {
                if (insideFunctionScope) {
                    symbolTable.exitScope();
                }
                enterFunctionScope((FunctionNode) child);
                insideFunctionScope = true;
            } else {
                visit(child);
            }
        }

        if (insideFunctionScope) {
            symbolTable.exitScope();
        }
        pendingRoute = null;
    }

    private void enterFunctionScope(FunctionNode node) {
        String routePath = "";
        if (pendingRoute != null) {
            routePath = pendingRoute.getRoutePath();
            symbolTable.define(routePath, SymbolKind.ROUTE, "route", node.getFunctionName(), pendingRoute.getLineNumber());
            pendingRoute = null;
        }

        String functionValue = routePath.isEmpty() ? "" : "route=" + routePath;
        symbolTable.define(node.getFunctionName(), SymbolKind.FUNCTION, "function", functionValue, node.getLineNumber());
        symbolTable.enterScope("function:" + node.getFunctionName());
        visitChildren(node);
    }

    private String firstChildName(ASTNode node) {
        if (node.getChildren().isEmpty()) {
            return "";
        }
        return node.getChildren().get(0).getNodeName();
    }

    private String findFirstLiteralValue(ASTNode node) {
        for (ASTNode child : node.getChildren()) {
            if (child instanceof LiteralNode) {
                return cleanString(((LiteralNode) child).getValue());
            }
        }
        return "";
    }

    private void defineTemplateArgumentReferences(FunctionCallNode node) {
        boolean skippedTemplateLiteral = false;
        for (ASTNode child : node.getChildren()) {
            if (child instanceof LiteralNode && !skippedTemplateLiteral) {
                skippedTemplateLiteral = true;
                continue;
            }

            if (child instanceof compiler.ast.KeyValueNode) {
                compiler.ast.KeyValueNode keyValueNode = (compiler.ast.KeyValueNode) child;
                String referencedName = findFirstVariableName(keyValueNode);
                if (!referencedName.isEmpty()) {
                    symbolTable.define(
                            referencedName,
                            SymbolKind.VARIABLE_REFERENCE,
                            "variable reference",
                            "passed_to_template",
                            keyValueNode.getLineNumber()
                    );
                }
            } else if (child instanceof VariableNode) {
                VariableNode variableNode = (VariableNode) child;
                symbolTable.define(
                        variableNode.getVariableName(),
                        SymbolKind.VARIABLE_REFERENCE,
                        "variable reference",
                        "passed_to_template",
                        variableNode.getLineNumber()
                );
            }
        }
    }

    private String findFirstVariableName(ASTNode node) {
        if (node instanceof VariableNode) {
            return ((VariableNode) node).getVariableName();
        }

        for (ASTNode child : node.getChildren()) {
            String result = findFirstVariableName(child);
            if (!result.isEmpty()) {
                return result;
            }
        }
        return "";
    }

    private boolean hasClassOrIdAttribute(ASTNode node) {
        for (ASTNode child : node.getChildren()) {
            if (child instanceof HtmlAttributeNode) {
                HtmlAttributeNode attributeNode = (HtmlAttributeNode) child;
                if ("class".equals(attributeNode.getAttributeName()) || "id".equals(attributeNode.getAttributeName())) {
                    return true;
                }
            }
        }
        return false;
    }

    private String cssSelectorType(String selector) {
        if (selector == null) {
            return "selector";
        }
        if (selector.startsWith(".")) {
            return "class selector";
        }
        if (selector.startsWith("#")) {
            return "id selector";
        }
        return "tag selector";
    }

    private String cssSelectorValue(String selector) {
        if (selector == null || selector.isEmpty()) {
            return "";
        }
        if (selector.startsWith(".") || selector.startsWith("#")) {
            return selector.substring(1);
        }
        return selector;
    }

    private String jinjaReferenceType(String expressionText) {
        return expressionText != null && expressionText.contains(".") ? "field reference" : "variable reference";
    }

    private String jinjaReferenceValue(String expressionText) {
        if (expressionText == null) {
            return "";
        }

        int dotIndex = expressionText.indexOf('.');
        if (dotIndex > 0) {
            return "base=" + expressionText.substring(0, dotIndex);
        }
        return "";
    }

    private String cleanString(String text) {
        if (text == null || text.length() < 2) {
            return text;
        }

        char first = text.charAt(0);
        char last = text.charAt(text.length() - 1);
        if ((first == '"' && last == '"') || (first == '\'' && last == '\'')) {
            return text.substring(1, text.length() - 1);
        }
        return text;
    }

    private String safe(String text) {
        return text == null ? "" : text;
    }
}
