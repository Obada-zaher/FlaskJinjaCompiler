package antlr;

// Generated from C:/Users/DELL/Desktop/CompilerProject/FlaskJinjaCompiler/grammars/WebLangParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link WebLangParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface WebLangParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link WebLangParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(WebLangParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(WebLangParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#pythonStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPythonStatement(WebLangParser.PythonStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#importStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportStatement(WebLangParser.ImportStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#appAssignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAppAssignment(WebLangParser.AppAssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#routeDecorator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRouteDecorator(WebLangParser.RouteDecoratorContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#functionDef}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDef(WebLangParser.FunctionDefContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#parameterList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameterList(WebLangParser.ParameterListContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#returnStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStatement(WebLangParser.ReturnStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(WebLangParser.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#listLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListLiteral(WebLangParser.ListLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#dictLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDictLiteral(WebLangParser.DictLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#keyValuePair}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitKeyValuePair(WebLangParser.KeyValuePairContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#dictKey}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDictKey(WebLangParser.DictKeyContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#functionCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionCall(WebLangParser.FunctionCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#callableName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCallableName(WebLangParser.CallableNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#argumentList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgumentList(WebLangParser.ArgumentListContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#argument}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgument(WebLangParser.ArgumentContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(WebLangParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#comparisonExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComparisonExpression(WebLangParser.ComparisonExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#additiveExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAdditiveExpression(WebLangParser.AdditiveExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#multiplicativeExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMultiplicativeExpression(WebLangParser.MultiplicativeExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimaryExpression(WebLangParser.PrimaryExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral(WebLangParser.LiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#variableAccess}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableAccess(WebLangParser.VariableAccessContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#variableName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableName(WebLangParser.VariableNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlElement(WebLangParser.HtmlElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#normalHtmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNormalHtmlElement(WebLangParser.NormalHtmlElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#openTag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOpenTag(WebLangParser.OpenTagContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#closeTag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCloseTag(WebLangParser.CloseTagContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#selfClosingTag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelfClosingTag(WebLangParser.SelfClosingTagContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#attribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttribute(WebLangParser.AttributeContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#attributeName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttributeName(WebLangParser.AttributeNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#attributeValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttributeValue(WebLangParser.AttributeValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#htmlContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlContent(WebLangParser.HtmlContentContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#htmlText}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlText(WebLangParser.HtmlTextContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#htmlTextAtom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlTextAtom(WebLangParser.HtmlTextAtomContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#tagName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTagName(WebLangParser.TagNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#htmlKeyword}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlKeyword(WebLangParser.HtmlKeywordContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#jinjaStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJinjaStatement(WebLangParser.JinjaStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#jinjaExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJinjaExpression(WebLangParser.JinjaExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#jinjaFor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJinjaFor(WebLangParser.JinjaForContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#jinjaIf}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJinjaIf(WebLangParser.JinjaIfContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#jinjaElse}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJinjaElse(WebLangParser.JinjaElseContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#jinjaEndFor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJinjaEndFor(WebLangParser.JinjaEndForContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#jinjaEndIf}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJinjaEndIf(WebLangParser.JinjaEndIfContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#cssBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssBlock(WebLangParser.CssBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#cssRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssRule(WebLangParser.CssRuleContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#cssSelector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssSelector(WebLangParser.CssSelectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#cssDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssDeclaration(WebLangParser.CssDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#cssProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssProperty(WebLangParser.CssPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#cssValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssValue(WebLangParser.CssValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#cssValueAtom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssValueAtom(WebLangParser.CssValueAtomContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#cssUnit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssUnit(WebLangParser.CssUnitContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#cssKeyword}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssKeyword(WebLangParser.CssKeywordContext ctx);
	/**
	 * Visit a parse tree produced by {@link WebLangParser#literalKeyword}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteralKeyword(WebLangParser.LiteralKeywordContext ctx);
}
