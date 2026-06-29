package compiler.visitor;

import antlr.WebLangParser;
import antlr.WebLangParserBaseVisitor;
import compiler.ast.ASTNode;
import compiler.ast.AssignmentNode;
import compiler.ast.CssBlockNode;
import compiler.ast.CssDeclarationNode;
import compiler.ast.CssRuleNode;
import compiler.ast.DictNode;
import compiler.ast.FlaskAppNode;
import compiler.ast.FunctionCallNode;
import compiler.ast.FunctionNode;
import compiler.ast.HtmlAttributeNode;
import compiler.ast.HtmlElementNode;
import compiler.ast.HtmlTextNode;
import compiler.ast.ImportNode;
import compiler.ast.JinjaExpressionNode;
import compiler.ast.JinjaForNode;
import compiler.ast.JinjaIfNode;
import compiler.ast.KeyValueNode;
import compiler.ast.ListNode;
import compiler.ast.LiteralNode;
import compiler.ast.PythonAstNode;
import compiler.ast.PythonProgramNode;
import compiler.ast.ReturnNode;
import compiler.ast.RouteNode;
import compiler.ast.TemplateAstNode;
import compiler.ast.TemplateProgramNode;
import compiler.ast.VariableNode;
import org.antlr.v4.runtime.ParserRuleContext;

public class ASTBuilderVisitor extends WebLangParserBaseVisitor<ASTNode> {
    private final PythonProgramNode pythonRoot;
    private final TemplateProgramNode templateRoot;
    private RouteNode pendingRouteNode;
    private FunctionNode currentFunctionNode;

    public ASTBuilderVisitor() {
        this.pythonRoot = new PythonProgramNode(1);
        this.templateRoot = new TemplateProgramNode(1);
    }

    public PythonProgramNode getPythonRoot() {
        return pythonRoot;
    }

    public TemplateProgramNode getTemplateRoot() {
        return templateRoot;
    }

    @Override
    public ASTNode visitProgram(WebLangParser.ProgramContext ctx) {
        for (WebLangParser.StatementContext statementContext : ctx.statement()) {
            ASTNode node = visit(statementContext);
            if (node instanceof PythonAstNode) {
                addPythonNode((PythonAstNode) node);
            } else if (node instanceof TemplateAstNode) {
                currentFunctionNode = null;
                templateRoot.addChild(node);
            }
        }

        return null;
    }

    @Override
    public ASTNode visitStatement(WebLangParser.StatementContext ctx) {
        if (ctx.pythonStatement() != null) {
            return visit(ctx.pythonStatement());
        }
        if (ctx.htmlElement() != null) {
            return visit(ctx.htmlElement());
        }
        if (ctx.jinjaStatement() != null) {
            return visit(ctx.jinjaStatement());
        }
        if (ctx.jinjaExpression() != null) {
            return visit(ctx.jinjaExpression());
        }
        if (ctx.cssBlock() != null) {
            return visit(ctx.cssBlock());
        }
        return null;
    }

    @Override
    public ASTNode visitPythonStatement(WebLangParser.PythonStatementContext ctx) {
        if (ctx.importStatement() != null) {
            return visit(ctx.importStatement());
        }
        if (ctx.appAssignment() != null) {
            return visit(ctx.appAssignment());
        }
        if (ctx.routeDecorator() != null) {
            return visit(ctx.routeDecorator());
        }
        if (ctx.functionDef() != null) {
            return visit(ctx.functionDef());
        }
        if (ctx.returnStatement() != null) {
            return visit(ctx.returnStatement());
        }
        if (ctx.assignment() != null) {
            return visit(ctx.assignment());
        }
        return null;
    }

    @Override
    public ASTNode visitImportStatement(WebLangParser.ImportStatementContext ctx) {
        return new ImportNode(ctx.IDENTIFIER().getText(), ctx.FLASK().getText(), line(ctx));
    }

    @Override
    public ASTNode visitAppAssignment(WebLangParser.AppAssignmentContext ctx) {
        String argument = ctx.expression() == null ? "" : ctx.expression().getText();
        FlaskAppNode node = new FlaskAppNode(ctx.APP().getText(), argument, line(ctx));
        addVisitedChild(node, ctx.expression());
        return node;
    }

    @Override
    public ASTNode visitRouteDecorator(WebLangParser.RouteDecoratorContext ctx) {
        return new RouteNode(cleanString(ctx.STRING().getText()), "", line(ctx));
    }

    @Override
    public ASTNode visitFunctionDef(WebLangParser.FunctionDefContext ctx) {
        return new FunctionNode(ctx.IDENTIFIER().getText(), line(ctx));
    }

    @Override
    public ASTNode visitReturnStatement(WebLangParser.ReturnStatementContext ctx) {
        ReturnNode node = new ReturnNode(line(ctx));
        addVisitedChild(node, ctx.expression());
        return node;
    }

    @Override
    public ASTNode visitAssignment(WebLangParser.AssignmentContext ctx) {
        AssignmentNode node = new AssignmentNode(ctx.variableName().getText(), line(ctx));
        addVisitedChild(node, ctx.expression());
        return node;
    }

    @Override
    public ASTNode visitListLiteral(WebLangParser.ListLiteralContext ctx) {
        ListNode node = new ListNode(line(ctx));
        for (WebLangParser.ExpressionContext expressionContext : ctx.expression()) {
            addVisitedChild(node, expressionContext);
        }
        return node;
    }

    @Override
    public ASTNode visitDictLiteral(WebLangParser.DictLiteralContext ctx) {
        DictNode node = new DictNode(line(ctx));
        for (WebLangParser.KeyValuePairContext keyValuePairContext : ctx.keyValuePair()) {
            addVisitedChild(node, keyValuePairContext);
        }
        return node;
    }

    @Override
    public ASTNode visitKeyValuePair(WebLangParser.KeyValuePairContext ctx) {
        KeyValueNode node = new KeyValueNode(cleanString(ctx.dictKey().getText()), line(ctx));
        addVisitedChild(node, ctx.expression());
        return node;
    }

    @Override
    public ASTNode visitFunctionCall(WebLangParser.FunctionCallContext ctx) {
        FunctionCallNode node = new FunctionCallNode(ctx.callableName().getText(), line(ctx));
        if (ctx.argumentList() != null) {
            for (WebLangParser.ArgumentContext argumentContext : ctx.argumentList().argument()) {
                ASTNode argumentNode = buildArgumentNode(argumentContext);
                if (argumentNode != null) {
                    node.addChild(argumentNode);
                }
            }
        }
        return node;
    }

    @Override
    public ASTNode visitVariableAccess(WebLangParser.VariableAccessContext ctx) {
        return new VariableNode(ctx.getText(), line(ctx));
    }

    @Override
    public ASTNode visitLiteral(WebLangParser.LiteralContext ctx) {
        return new LiteralNode(ctx.getText(), line(ctx));
    }

    @Override
    public ASTNode visitExpression(WebLangParser.ExpressionContext ctx) {
        return visit(ctx.comparisonExpression());
    }

    @Override
    public ASTNode visitComparisonExpression(WebLangParser.ComparisonExpressionContext ctx) {
        if (ctx.additiveExpression().size() == 1) {
            return visit(ctx.additiveExpression(0));
        }
        return new LiteralNode(ctx.getText(), line(ctx));
    }

    @Override
    public ASTNode visitAdditiveExpression(WebLangParser.AdditiveExpressionContext ctx) {
        if (ctx.multiplicativeExpression().size() == 1) {
            return visit(ctx.multiplicativeExpression(0));
        }
        return new LiteralNode(ctx.getText(), line(ctx));
    }

    @Override
    public ASTNode visitMultiplicativeExpression(WebLangParser.MultiplicativeExpressionContext ctx) {
        if (ctx.primaryExpression().size() == 1) {
            return visit(ctx.primaryExpression(0));
        }
        return new LiteralNode(ctx.getText(), line(ctx));
    }

    @Override
    public ASTNode visitPrimaryExpression(WebLangParser.PrimaryExpressionContext ctx) {
        if (ctx.literal() != null) {
            return visit(ctx.literal());
        }
        if (ctx.listLiteral() != null) {
            return visit(ctx.listLiteral());
        }
        if (ctx.dictLiteral() != null) {
            return visit(ctx.dictLiteral());
        }
        if (ctx.functionCall() != null) {
            return visit(ctx.functionCall());
        }
        if (ctx.variableAccess() != null) {
            return visit(ctx.variableAccess());
        }
        if (ctx.expression() != null) {
            return visit(ctx.expression());
        }
        return null;
    }

    @Override
    public ASTNode visitHtmlElement(WebLangParser.HtmlElementContext ctx) {
        if (ctx.normalHtmlElement() != null) {
            return visit(ctx.normalHtmlElement());
        }
        if (ctx.selfClosingTag() != null) {
            return visit(ctx.selfClosingTag());
        }
        return null;
    }

    @Override
    public ASTNode visitNormalHtmlElement(WebLangParser.NormalHtmlElementContext ctx) {
        HtmlElementNode node = new HtmlElementNode(ctx.openTag().tagName().getText(), line(ctx));
        for (WebLangParser.AttributeContext attributeContext : ctx.openTag().attribute()) {
            addVisitedChild(node, attributeContext);
        }
        for (WebLangParser.HtmlContentContext htmlContentContext : ctx.htmlContent()) {
            addVisitedChild(node, htmlContentContext);
        }
        return node;
    }

    @Override
    public ASTNode visitSelfClosingTag(WebLangParser.SelfClosingTagContext ctx) {
        HtmlElementNode node = new HtmlElementNode(ctx.tagName().getText(), line(ctx));
        for (WebLangParser.AttributeContext attributeContext : ctx.attribute()) {
            addVisitedChild(node, attributeContext);
        }
        return node;
    }

    @Override
    public ASTNode visitAttribute(WebLangParser.AttributeContext ctx) {
        return new HtmlAttributeNode(
                ctx.attributeName().getText(),
                cleanString(ctx.attributeValue().getText()),
                line(ctx)
        );
    }

    @Override
    public ASTNode visitHtmlContent(WebLangParser.HtmlContentContext ctx) {
        if (ctx.htmlElement() != null) {
            return visit(ctx.htmlElement());
        }
        if (ctx.cssBlock() != null) {
            return visit(ctx.cssBlock());
        }
        if (ctx.jinjaStatement() != null) {
            return visit(ctx.jinjaStatement());
        }
        if (ctx.jinjaExpression() != null) {
            return visit(ctx.jinjaExpression());
        }
        if (ctx.htmlText() != null) {
            return visit(ctx.htmlText());
        }
        return null;
    }

    @Override
    public ASTNode visitHtmlText(WebLangParser.HtmlTextContext ctx) {
        return new HtmlTextNode(joinHtmlText(ctx), line(ctx));
    }

    @Override
    public ASTNode visitJinjaStatement(WebLangParser.JinjaStatementContext ctx) {
        if (ctx.jinjaFor() != null) {
            return visit(ctx.jinjaFor());
        }
        if (ctx.jinjaIf() != null) {
            return visit(ctx.jinjaIf());
        }
        return null;
    }

    @Override
    public ASTNode visitJinjaExpression(WebLangParser.JinjaExpressionContext ctx) {
        return new JinjaExpressionNode(ctx.expression().getText(), line(ctx));
    }

    @Override
    public ASTNode visitJinjaFor(WebLangParser.JinjaForContext ctx) {
        JinjaForNode node = new JinjaForNode(
                ctx.variableName().getText(),
                ctx.expression().getText(),
                line(ctx)
        );
        for (WebLangParser.HtmlContentContext htmlContentContext : ctx.htmlContent()) {
            addVisitedChild(node, htmlContentContext);
        }
        return node;
    }

    @Override
    public ASTNode visitJinjaIf(WebLangParser.JinjaIfContext ctx) {
        JinjaIfNode node = new JinjaIfNode(ctx.expression().getText(), line(ctx));
        for (WebLangParser.HtmlContentContext htmlContentContext : ctx.htmlContent()) {
            addVisitedChild(node, htmlContentContext);
        }
        if (ctx.jinjaElse() != null) {
            HtmlTextNode elseNode = new HtmlTextNode("else", line(ctx.jinjaElse()));
            for (WebLangParser.HtmlContentContext htmlContentContext : ctx.jinjaElse().htmlContent()) {
                addVisitedChild(elseNode, htmlContentContext);
            }
            node.addChild(elseNode);
        }
        return node;
    }

    @Override
    public ASTNode visitCssBlock(WebLangParser.CssBlockContext ctx) {
        CssBlockNode node = new CssBlockNode(line(ctx));
        for (WebLangParser.CssRuleContext cssRuleContext : ctx.cssRule()) {
            addVisitedChild(node, cssRuleContext);
        }
        return node;
    }

    @Override
    public ASTNode visitCssRule(WebLangParser.CssRuleContext ctx) {
        CssRuleNode node = new CssRuleNode(ctx.cssSelector().getText(), line(ctx));
        for (WebLangParser.CssDeclarationContext cssDeclarationContext : ctx.cssDeclaration()) {
            addVisitedChild(node, cssDeclarationContext);
        }
        return node;
    }

    @Override
    public ASTNode visitCssDeclaration(WebLangParser.CssDeclarationContext ctx) {
        return new CssDeclarationNode(
                ctx.cssProperty().getText(),
                ctx.cssValue().getText(),
                line(ctx)
        );
    }

    private ASTNode buildArgumentNode(WebLangParser.ArgumentContext ctx) {
        if (ctx.variableName() != null && ctx.expression() != null) {
            KeyValueNode node = new KeyValueNode(ctx.variableName().getText(), line(ctx));
            addVisitedChild(node, ctx.expression());
            return node;
        }
        if (ctx.expression() != null) {
            return visit(ctx.expression());
        }
        return null;
    }

    private void addVisitedChild(ASTNode parent, ParserRuleContext childContext) {
        if (childContext == null) {
            return;
        }

        ASTNode child = visit(childContext);
        if (child != null) {
            parent.addChild(child);
        }
    }

    private void addPythonNode(PythonAstNode node) {
        if (node instanceof RouteNode) {
            pendingRouteNode = (RouteNode) node;
            currentFunctionNode = null;
            pythonRoot.addChild(node);
            return;
        }

        if (node instanceof FunctionNode) {
            currentFunctionNode = (FunctionNode) node;
            if (pendingRouteNode != null) {
                pendingRouteNode.setFunctionName(currentFunctionNode.getFunctionName());
                pendingRouteNode = null;
            }
            pythonRoot.addChild(node);
            return;
        }

        if (node instanceof ReturnNode && currentFunctionNode != null) {
            currentFunctionNode.addChild(node);
            return;
        }

        pythonRoot.addChild(node);
    }

    private String joinHtmlText(WebLangParser.HtmlTextContext ctx) {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < ctx.htmlTextAtom().size(); i++) {
            if (i > 0) {
                text.append(' ');
            }
            text.append(ctx.htmlTextAtom(i).getText());
        }
        return text.toString();
    }

    private int line(ParserRuleContext ctx) {
        return ctx.getStart().getLine();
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
}
