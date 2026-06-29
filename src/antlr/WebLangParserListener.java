package antlr;

// Generated from C:/Users/DELL/Desktop/CompilerProject/FlaskJinjaCompiler/grammars/WebLangParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link WebLangParser}.
 */
public interface WebLangParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link WebLangParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(WebLangParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(WebLangParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(WebLangParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(WebLangParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#pythonStatement}.
	 * @param ctx the parse tree
	 */
	void enterPythonStatement(WebLangParser.PythonStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#pythonStatement}.
	 * @param ctx the parse tree
	 */
	void exitPythonStatement(WebLangParser.PythonStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void enterImportStatement(WebLangParser.ImportStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void exitImportStatement(WebLangParser.ImportStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#appAssignment}.
	 * @param ctx the parse tree
	 */
	void enterAppAssignment(WebLangParser.AppAssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#appAssignment}.
	 * @param ctx the parse tree
	 */
	void exitAppAssignment(WebLangParser.AppAssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#routeDecorator}.
	 * @param ctx the parse tree
	 */
	void enterRouteDecorator(WebLangParser.RouteDecoratorContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#routeDecorator}.
	 * @param ctx the parse tree
	 */
	void exitRouteDecorator(WebLangParser.RouteDecoratorContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#functionDef}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDef(WebLangParser.FunctionDefContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#functionDef}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDef(WebLangParser.FunctionDefContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#parameterList}.
	 * @param ctx the parse tree
	 */
	void enterParameterList(WebLangParser.ParameterListContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#parameterList}.
	 * @param ctx the parse tree
	 */
	void exitParameterList(WebLangParser.ParameterListContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStatement(WebLangParser.ReturnStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStatement(WebLangParser.ReturnStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(WebLangParser.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(WebLangParser.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#listLiteral}.
	 * @param ctx the parse tree
	 */
	void enterListLiteral(WebLangParser.ListLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#listLiteral}.
	 * @param ctx the parse tree
	 */
	void exitListLiteral(WebLangParser.ListLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#dictLiteral}.
	 * @param ctx the parse tree
	 */
	void enterDictLiteral(WebLangParser.DictLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#dictLiteral}.
	 * @param ctx the parse tree
	 */
	void exitDictLiteral(WebLangParser.DictLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#keyValuePair}.
	 * @param ctx the parse tree
	 */
	void enterKeyValuePair(WebLangParser.KeyValuePairContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#keyValuePair}.
	 * @param ctx the parse tree
	 */
	void exitKeyValuePair(WebLangParser.KeyValuePairContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#dictKey}.
	 * @param ctx the parse tree
	 */
	void enterDictKey(WebLangParser.DictKeyContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#dictKey}.
	 * @param ctx the parse tree
	 */
	void exitDictKey(WebLangParser.DictKeyContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#functionCall}.
	 * @param ctx the parse tree
	 */
	void enterFunctionCall(WebLangParser.FunctionCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#functionCall}.
	 * @param ctx the parse tree
	 */
	void exitFunctionCall(WebLangParser.FunctionCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#callableName}.
	 * @param ctx the parse tree
	 */
	void enterCallableName(WebLangParser.CallableNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#callableName}.
	 * @param ctx the parse tree
	 */
	void exitCallableName(WebLangParser.CallableNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#argumentList}.
	 * @param ctx the parse tree
	 */
	void enterArgumentList(WebLangParser.ArgumentListContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#argumentList}.
	 * @param ctx the parse tree
	 */
	void exitArgumentList(WebLangParser.ArgumentListContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#argument}.
	 * @param ctx the parse tree
	 */
	void enterArgument(WebLangParser.ArgumentContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#argument}.
	 * @param ctx the parse tree
	 */
	void exitArgument(WebLangParser.ArgumentContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(WebLangParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(WebLangParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#comparisonExpression}.
	 * @param ctx the parse tree
	 */
	void enterComparisonExpression(WebLangParser.ComparisonExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#comparisonExpression}.
	 * @param ctx the parse tree
	 */
	void exitComparisonExpression(WebLangParser.ComparisonExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#additiveExpression}.
	 * @param ctx the parse tree
	 */
	void enterAdditiveExpression(WebLangParser.AdditiveExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#additiveExpression}.
	 * @param ctx the parse tree
	 */
	void exitAdditiveExpression(WebLangParser.AdditiveExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#multiplicativeExpression}.
	 * @param ctx the parse tree
	 */
	void enterMultiplicativeExpression(WebLangParser.MultiplicativeExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#multiplicativeExpression}.
	 * @param ctx the parse tree
	 */
	void exitMultiplicativeExpression(WebLangParser.MultiplicativeExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterPrimaryExpression(WebLangParser.PrimaryExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitPrimaryExpression(WebLangParser.PrimaryExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteral(WebLangParser.LiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteral(WebLangParser.LiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#variableAccess}.
	 * @param ctx the parse tree
	 */
	void enterVariableAccess(WebLangParser.VariableAccessContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#variableAccess}.
	 * @param ctx the parse tree
	 */
	void exitVariableAccess(WebLangParser.VariableAccessContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#variableName}.
	 * @param ctx the parse tree
	 */
	void enterVariableName(WebLangParser.VariableNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#variableName}.
	 * @param ctx the parse tree
	 */
	void exitVariableName(WebLangParser.VariableNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void enterHtmlElement(WebLangParser.HtmlElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void exitHtmlElement(WebLangParser.HtmlElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#normalHtmlElement}.
	 * @param ctx the parse tree
	 */
	void enterNormalHtmlElement(WebLangParser.NormalHtmlElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#normalHtmlElement}.
	 * @param ctx the parse tree
	 */
	void exitNormalHtmlElement(WebLangParser.NormalHtmlElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#openTag}.
	 * @param ctx the parse tree
	 */
	void enterOpenTag(WebLangParser.OpenTagContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#openTag}.
	 * @param ctx the parse tree
	 */
	void exitOpenTag(WebLangParser.OpenTagContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#closeTag}.
	 * @param ctx the parse tree
	 */
	void enterCloseTag(WebLangParser.CloseTagContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#closeTag}.
	 * @param ctx the parse tree
	 */
	void exitCloseTag(WebLangParser.CloseTagContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#selfClosingTag}.
	 * @param ctx the parse tree
	 */
	void enterSelfClosingTag(WebLangParser.SelfClosingTagContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#selfClosingTag}.
	 * @param ctx the parse tree
	 */
	void exitSelfClosingTag(WebLangParser.SelfClosingTagContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#attribute}.
	 * @param ctx the parse tree
	 */
	void enterAttribute(WebLangParser.AttributeContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#attribute}.
	 * @param ctx the parse tree
	 */
	void exitAttribute(WebLangParser.AttributeContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#attributeName}.
	 * @param ctx the parse tree
	 */
	void enterAttributeName(WebLangParser.AttributeNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#attributeName}.
	 * @param ctx the parse tree
	 */
	void exitAttributeName(WebLangParser.AttributeNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#attributeValue}.
	 * @param ctx the parse tree
	 */
	void enterAttributeValue(WebLangParser.AttributeValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#attributeValue}.
	 * @param ctx the parse tree
	 */
	void exitAttributeValue(WebLangParser.AttributeValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void enterHtmlContent(WebLangParser.HtmlContentContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void exitHtmlContent(WebLangParser.HtmlContentContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#htmlText}.
	 * @param ctx the parse tree
	 */
	void enterHtmlText(WebLangParser.HtmlTextContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#htmlText}.
	 * @param ctx the parse tree
	 */
	void exitHtmlText(WebLangParser.HtmlTextContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#htmlTextAtom}.
	 * @param ctx the parse tree
	 */
	void enterHtmlTextAtom(WebLangParser.HtmlTextAtomContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#htmlTextAtom}.
	 * @param ctx the parse tree
	 */
	void exitHtmlTextAtom(WebLangParser.HtmlTextAtomContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#tagName}.
	 * @param ctx the parse tree
	 */
	void enterTagName(WebLangParser.TagNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#tagName}.
	 * @param ctx the parse tree
	 */
	void exitTagName(WebLangParser.TagNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#htmlKeyword}.
	 * @param ctx the parse tree
	 */
	void enterHtmlKeyword(WebLangParser.HtmlKeywordContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#htmlKeyword}.
	 * @param ctx the parse tree
	 */
	void exitHtmlKeyword(WebLangParser.HtmlKeywordContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#jinjaStatement}.
	 * @param ctx the parse tree
	 */
	void enterJinjaStatement(WebLangParser.JinjaStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#jinjaStatement}.
	 * @param ctx the parse tree
	 */
	void exitJinjaStatement(WebLangParser.JinjaStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#jinjaExpression}.
	 * @param ctx the parse tree
	 */
	void enterJinjaExpression(WebLangParser.JinjaExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#jinjaExpression}.
	 * @param ctx the parse tree
	 */
	void exitJinjaExpression(WebLangParser.JinjaExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#jinjaFor}.
	 * @param ctx the parse tree
	 */
	void enterJinjaFor(WebLangParser.JinjaForContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#jinjaFor}.
	 * @param ctx the parse tree
	 */
	void exitJinjaFor(WebLangParser.JinjaForContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#jinjaIf}.
	 * @param ctx the parse tree
	 */
	void enterJinjaIf(WebLangParser.JinjaIfContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#jinjaIf}.
	 * @param ctx the parse tree
	 */
	void exitJinjaIf(WebLangParser.JinjaIfContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#jinjaElse}.
	 * @param ctx the parse tree
	 */
	void enterJinjaElse(WebLangParser.JinjaElseContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#jinjaElse}.
	 * @param ctx the parse tree
	 */
	void exitJinjaElse(WebLangParser.JinjaElseContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#jinjaEndFor}.
	 * @param ctx the parse tree
	 */
	void enterJinjaEndFor(WebLangParser.JinjaEndForContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#jinjaEndFor}.
	 * @param ctx the parse tree
	 */
	void exitJinjaEndFor(WebLangParser.JinjaEndForContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#jinjaEndIf}.
	 * @param ctx the parse tree
	 */
	void enterJinjaEndIf(WebLangParser.JinjaEndIfContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#jinjaEndIf}.
	 * @param ctx the parse tree
	 */
	void exitJinjaEndIf(WebLangParser.JinjaEndIfContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#cssBlock}.
	 * @param ctx the parse tree
	 */
	void enterCssBlock(WebLangParser.CssBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#cssBlock}.
	 * @param ctx the parse tree
	 */
	void exitCssBlock(WebLangParser.CssBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#cssRule}.
	 * @param ctx the parse tree
	 */
	void enterCssRule(WebLangParser.CssRuleContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#cssRule}.
	 * @param ctx the parse tree
	 */
	void exitCssRule(WebLangParser.CssRuleContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#cssSelector}.
	 * @param ctx the parse tree
	 */
	void enterCssSelector(WebLangParser.CssSelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#cssSelector}.
	 * @param ctx the parse tree
	 */
	void exitCssSelector(WebLangParser.CssSelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#cssDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterCssDeclaration(WebLangParser.CssDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#cssDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitCssDeclaration(WebLangParser.CssDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#cssProperty}.
	 * @param ctx the parse tree
	 */
	void enterCssProperty(WebLangParser.CssPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#cssProperty}.
	 * @param ctx the parse tree
	 */
	void exitCssProperty(WebLangParser.CssPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#cssValue}.
	 * @param ctx the parse tree
	 */
	void enterCssValue(WebLangParser.CssValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#cssValue}.
	 * @param ctx the parse tree
	 */
	void exitCssValue(WebLangParser.CssValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#cssValueAtom}.
	 * @param ctx the parse tree
	 */
	void enterCssValueAtom(WebLangParser.CssValueAtomContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#cssValueAtom}.
	 * @param ctx the parse tree
	 */
	void exitCssValueAtom(WebLangParser.CssValueAtomContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#cssUnit}.
	 * @param ctx the parse tree
	 */
	void enterCssUnit(WebLangParser.CssUnitContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#cssUnit}.
	 * @param ctx the parse tree
	 */
	void exitCssUnit(WebLangParser.CssUnitContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#cssKeyword}.
	 * @param ctx the parse tree
	 */
	void enterCssKeyword(WebLangParser.CssKeywordContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#cssKeyword}.
	 * @param ctx the parse tree
	 */
	void exitCssKeyword(WebLangParser.CssKeywordContext ctx);
	/**
	 * Enter a parse tree produced by {@link WebLangParser#literalKeyword}.
	 * @param ctx the parse tree
	 */
	void enterLiteralKeyword(WebLangParser.LiteralKeywordContext ctx);
	/**
	 * Exit a parse tree produced by {@link WebLangParser#literalKeyword}.
	 * @param ctx the parse tree
	 */
	void exitLiteralKeyword(WebLangParser.LiteralKeywordContext ctx);
}
