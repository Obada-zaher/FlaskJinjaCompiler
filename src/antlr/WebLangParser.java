package antlr;

// Generated from C:/Users/DELL/Desktop/CompilerProject/FlaskJinjaCompiler/grammars/WebLangParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class WebLangParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		FROM=1, IMPORT=2, FLASK=3, APP=4, ROUTE=5, DEF=6, RETURN=7, RENDER_TEMPLATE=8, 
		TRUE=9, FALSE=10, NONE=11, JINJA_EXPR_OPEN=12, JINJA_EXPR_CLOSE=13, JINJA_STMT_OPEN=14, 
		JINJA_STMT_CLOSE=15, FOR=16, IN=17, ENDFOR=18, IF=19, ELSE=20, ENDIF=21, 
		HTML_COMMENT=22, TAG_CLOSE_OPEN=23, TAG_SELF_CLOSE=24, TAG_OPEN=25, TAG_CLOSE=26, 
		HTML=27, HEAD=28, BODY=29, TITLE=30, DIV=31, H1=32, H2=33, P=34, UL=35, 
		LI=36, A=37, IMG=38, FORM=39, INPUT=40, BUTTON=41, TABLE=42, TR=43, TD=44, 
		TH=45, CLASS=46, ID=47, HREF=48, SRC=49, ALT=50, METHOD=51, ACTION=52, 
		TYPE=53, VALUE=54, NAME=55, STYLE=56, COLOR=57, BACKGROUND=58, FONT_SIZE=59, 
		MARGIN=60, PADDING=61, BORDER=62, PX=63, EM=64, REM=65, PERCENT=66, HEX_COLOR=67, 
		CSS_ID_SELECTOR=68, EQUAL_EQUAL=69, NOT_EQUAL=70, LESS_EQUAL=71, GREATER_EQUAL=72, 
		AT=73, LEFT_PAREN=74, RIGHT_PAREN=75, LEFT_BRACKET=76, RIGHT_BRACKET=77, 
		LEFT_BRACE=78, RIGHT_BRACE=79, COMMA=80, COLON=81, SEMICOLON=82, DOT=83, 
		EQUALS=84, PLUS=85, MINUS=86, STAR=87, SLASH=88, STRING=89, NUMBER=90, 
		IDENTIFIER=91, PYTHON_COMMENT=92, CSS_COMMENT=93, WS=94;
	public static final int
		RULE_program = 0, RULE_statement = 1, RULE_pythonStatement = 2, RULE_importStatement = 3, 
		RULE_appAssignment = 4, RULE_routeDecorator = 5, RULE_functionDef = 6, 
		RULE_parameterList = 7, RULE_returnStatement = 8, RULE_assignment = 9, 
		RULE_listLiteral = 10, RULE_dictLiteral = 11, RULE_keyValuePair = 12, 
		RULE_dictKey = 13, RULE_functionCall = 14, RULE_callableName = 15, RULE_argumentList = 16, 
		RULE_argument = 17, RULE_expression = 18, RULE_comparisonExpression = 19, 
		RULE_additiveExpression = 20, RULE_multiplicativeExpression = 21, RULE_primaryExpression = 22, 
		RULE_literal = 23, RULE_variableAccess = 24, RULE_variableName = 25, RULE_htmlElement = 26, 
		RULE_normalHtmlElement = 27, RULE_openTag = 28, RULE_closeTag = 29, RULE_selfClosingTag = 30, 
		RULE_attribute = 31, RULE_attributeName = 32, RULE_attributeValue = 33, 
		RULE_htmlContent = 34, RULE_htmlText = 35, RULE_htmlTextAtom = 36, RULE_tagName = 37, 
		RULE_htmlKeyword = 38, RULE_jinjaStatement = 39, RULE_jinjaExpression = 40, 
		RULE_jinjaFor = 41, RULE_jinjaIf = 42, RULE_jinjaElse = 43, RULE_jinjaEndFor = 44, 
		RULE_jinjaEndIf = 45, RULE_cssBlock = 46, RULE_cssRule = 47, RULE_cssSelector = 48, 
		RULE_cssDeclaration = 49, RULE_cssProperty = 50, RULE_cssValue = 51, RULE_cssValueAtom = 52, 
		RULE_cssUnit = 53, RULE_cssKeyword = 54, RULE_literalKeyword = 55;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "statement", "pythonStatement", "importStatement", "appAssignment", 
			"routeDecorator", "functionDef", "parameterList", "returnStatement", 
			"assignment", "listLiteral", "dictLiteral", "keyValuePair", "dictKey", 
			"functionCall", "callableName", "argumentList", "argument", "expression", 
			"comparisonExpression", "additiveExpression", "multiplicativeExpression", 
			"primaryExpression", "literal", "variableAccess", "variableName", "htmlElement", 
			"normalHtmlElement", "openTag", "closeTag", "selfClosingTag", "attribute", 
			"attributeName", "attributeValue", "htmlContent", "htmlText", "htmlTextAtom", 
			"tagName", "htmlKeyword", "jinjaStatement", "jinjaExpression", "jinjaFor", 
			"jinjaIf", "jinjaElse", "jinjaEndFor", "jinjaEndIf", "cssBlock", "cssRule", 
			"cssSelector", "cssDeclaration", "cssProperty", "cssValue", "cssValueAtom", 
			"cssUnit", "cssKeyword", "literalKeyword"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'from'", "'import'", "'Flask'", "'app'", "'route'", "'def'", "'return'", 
			"'render_template'", null, null, null, "'{{'", "'}}'", "'{%'", "'%}'", 
			"'for'", "'in'", "'endfor'", "'if'", "'else'", "'endif'", null, "'</'", 
			"'/>'", "'<'", "'>'", "'html'", "'head'", "'body'", "'title'", "'div'", 
			"'h1'", "'h2'", "'p'", "'ul'", "'li'", "'a'", "'img'", "'form'", "'input'", 
			"'button'", "'table'", "'tr'", "'td'", "'th'", "'class'", "'id'", "'href'", 
			"'src'", "'alt'", "'method'", "'action'", "'type'", "'value'", "'name'", 
			"'style'", "'color'", "'background'", "'font-size'", "'margin'", "'padding'", 
			"'border'", "'px'", "'em'", "'rem'", "'%'", null, null, "'=='", "'!='", 
			"'<='", "'>='", "'@'", "'('", "')'", "'['", "']'", "'{'", "'}'", "','", 
			"':'", "';'", "'.'", "'='", "'+'", "'-'", "'*'", "'/'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "FROM", "IMPORT", "FLASK", "APP", "ROUTE", "DEF", "RETURN", "RENDER_TEMPLATE", 
			"TRUE", "FALSE", "NONE", "JINJA_EXPR_OPEN", "JINJA_EXPR_CLOSE", "JINJA_STMT_OPEN", 
			"JINJA_STMT_CLOSE", "FOR", "IN", "ENDFOR", "IF", "ELSE", "ENDIF", "HTML_COMMENT", 
			"TAG_CLOSE_OPEN", "TAG_SELF_CLOSE", "TAG_OPEN", "TAG_CLOSE", "HTML", 
			"HEAD", "BODY", "TITLE", "DIV", "H1", "H2", "P", "UL", "LI", "A", "IMG", 
			"FORM", "INPUT", "BUTTON", "TABLE", "TR", "TD", "TH", "CLASS", "ID", 
			"HREF", "SRC", "ALT", "METHOD", "ACTION", "TYPE", "VALUE", "NAME", "STYLE", 
			"COLOR", "BACKGROUND", "FONT_SIZE", "MARGIN", "PADDING", "BORDER", "PX", 
			"EM", "REM", "PERCENT", "HEX_COLOR", "CSS_ID_SELECTOR", "EQUAL_EQUAL", 
			"NOT_EQUAL", "LESS_EQUAL", "GREATER_EQUAL", "AT", "LEFT_PAREN", "RIGHT_PAREN", 
			"LEFT_BRACKET", "RIGHT_BRACKET", "LEFT_BRACE", "RIGHT_BRACE", "COMMA", 
			"COLON", "SEMICOLON", "DOT", "EQUALS", "PLUS", "MINUS", "STAR", "SLASH", 
			"STRING", "NUMBER", "IDENTIFIER", "PYTHON_COMMENT", "CSS_COMMENT", "WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "WebLangParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public WebLangParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(WebLangParser.EOF, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(115);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 63261501049295058L) != 0) || _la==AT || _la==IDENTIFIER) {
				{
				{
				setState(112);
				statement();
				}
				}
				setState(117);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(118);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public PythonStatementContext pythonStatement() {
			return getRuleContext(PythonStatementContext.class,0);
		}
		public CssBlockContext cssBlock() {
			return getRuleContext(CssBlockContext.class,0);
		}
		public HtmlElementContext htmlElement() {
			return getRuleContext(HtmlElementContext.class,0);
		}
		public JinjaStatementContext jinjaStatement() {
			return getRuleContext(JinjaStatementContext.class,0);
		}
		public JinjaExpressionContext jinjaExpression() {
			return getRuleContext(JinjaExpressionContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_statement);
		try {
			setState(125);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,1,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(120);
				pythonStatement();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(121);
				cssBlock();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(122);
				htmlElement();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(123);
				jinjaStatement();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(124);
				jinjaExpression();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PythonStatementContext extends ParserRuleContext {
		public ImportStatementContext importStatement() {
			return getRuleContext(ImportStatementContext.class,0);
		}
		public AppAssignmentContext appAssignment() {
			return getRuleContext(AppAssignmentContext.class,0);
		}
		public RouteDecoratorContext routeDecorator() {
			return getRuleContext(RouteDecoratorContext.class,0);
		}
		public FunctionDefContext functionDef() {
			return getRuleContext(FunctionDefContext.class,0);
		}
		public ReturnStatementContext returnStatement() {
			return getRuleContext(ReturnStatementContext.class,0);
		}
		public AssignmentContext assignment() {
			return getRuleContext(AssignmentContext.class,0);
		}
		public PythonStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pythonStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterPythonStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitPythonStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitPythonStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PythonStatementContext pythonStatement() throws RecognitionException {
		PythonStatementContext _localctx = new PythonStatementContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_pythonStatement);
		try {
			setState(133);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,2,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(127);
				importStatement();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(128);
				appAssignment();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(129);
				routeDecorator();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(130);
				functionDef();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(131);
				returnStatement();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(132);
				assignment();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImportStatementContext extends ParserRuleContext {
		public TerminalNode FROM() { return getToken(WebLangParser.FROM, 0); }
		public TerminalNode IDENTIFIER() { return getToken(WebLangParser.IDENTIFIER, 0); }
		public TerminalNode IMPORT() { return getToken(WebLangParser.IMPORT, 0); }
		public TerminalNode FLASK() { return getToken(WebLangParser.FLASK, 0); }
		public ImportStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterImportStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitImportStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitImportStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportStatementContext importStatement() throws RecognitionException {
		ImportStatementContext _localctx = new ImportStatementContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_importStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(135);
			match(FROM);
			setState(136);
			match(IDENTIFIER);
			setState(137);
			match(IMPORT);
			setState(138);
			match(FLASK);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AppAssignmentContext extends ParserRuleContext {
		public TerminalNode APP() { return getToken(WebLangParser.APP, 0); }
		public TerminalNode EQUALS() { return getToken(WebLangParser.EQUALS, 0); }
		public TerminalNode FLASK() { return getToken(WebLangParser.FLASK, 0); }
		public TerminalNode LEFT_PAREN() { return getToken(WebLangParser.LEFT_PAREN, 0); }
		public TerminalNode RIGHT_PAREN() { return getToken(WebLangParser.RIGHT_PAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public AppAssignmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_appAssignment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterAppAssignment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitAppAssignment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitAppAssignment(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AppAssignmentContext appAssignment() throws RecognitionException {
		AppAssignmentContext _localctx = new AppAssignmentContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_appAssignment);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(140);
			match(APP);
			setState(141);
			match(EQUALS);
			setState(142);
			match(FLASK);
			setState(143);
			match(LEFT_PAREN);
			setState(145);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 63261501015723800L) != 0) || ((((_la - 74)) & ~0x3f) == 0 && ((1L << (_la - 74)) & 229397L) != 0)) {
				{
				setState(144);
				expression();
				}
			}

			setState(147);
			match(RIGHT_PAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RouteDecoratorContext extends ParserRuleContext {
		public TerminalNode AT() { return getToken(WebLangParser.AT, 0); }
		public TerminalNode APP() { return getToken(WebLangParser.APP, 0); }
		public TerminalNode DOT() { return getToken(WebLangParser.DOT, 0); }
		public TerminalNode ROUTE() { return getToken(WebLangParser.ROUTE, 0); }
		public TerminalNode LEFT_PAREN() { return getToken(WebLangParser.LEFT_PAREN, 0); }
		public TerminalNode STRING() { return getToken(WebLangParser.STRING, 0); }
		public TerminalNode RIGHT_PAREN() { return getToken(WebLangParser.RIGHT_PAREN, 0); }
		public RouteDecoratorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_routeDecorator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterRouteDecorator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitRouteDecorator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitRouteDecorator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RouteDecoratorContext routeDecorator() throws RecognitionException {
		RouteDecoratorContext _localctx = new RouteDecoratorContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_routeDecorator);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(149);
			match(AT);
			setState(150);
			match(APP);
			setState(151);
			match(DOT);
			setState(152);
			match(ROUTE);
			setState(153);
			match(LEFT_PAREN);
			setState(154);
			match(STRING);
			setState(155);
			match(RIGHT_PAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionDefContext extends ParserRuleContext {
		public TerminalNode DEF() { return getToken(WebLangParser.DEF, 0); }
		public TerminalNode IDENTIFIER() { return getToken(WebLangParser.IDENTIFIER, 0); }
		public TerminalNode LEFT_PAREN() { return getToken(WebLangParser.LEFT_PAREN, 0); }
		public TerminalNode RIGHT_PAREN() { return getToken(WebLangParser.RIGHT_PAREN, 0); }
		public TerminalNode COLON() { return getToken(WebLangParser.COLON, 0); }
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public FunctionDefContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionDef; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterFunctionDef(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitFunctionDef(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitFunctionDef(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionDefContext functionDef() throws RecognitionException {
		FunctionDefContext _localctx = new FunctionDefContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_functionDef);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(157);
			match(DEF);
			setState(158);
			match(IDENTIFIER);
			setState(159);
			match(LEFT_PAREN);
			setState(161);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENTIFIER) {
				{
				setState(160);
				parameterList();
				}
			}

			setState(163);
			match(RIGHT_PAREN);
			setState(164);
			match(COLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParameterListContext extends ParserRuleContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(WebLangParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(WebLangParser.IDENTIFIER, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(WebLangParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(WebLangParser.COMMA, i);
		}
		public ParameterListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameterList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterParameterList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitParameterList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitParameterList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterListContext parameterList() throws RecognitionException {
		ParameterListContext _localctx = new ParameterListContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_parameterList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(166);
			match(IDENTIFIER);
			setState(171);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(167);
				match(COMMA);
				setState(168);
				match(IDENTIFIER);
				}
				}
				setState(173);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReturnStatementContext extends ParserRuleContext {
		public TerminalNode RETURN() { return getToken(WebLangParser.RETURN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ReturnStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_returnStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterReturnStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitReturnStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitReturnStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ReturnStatementContext returnStatement() throws RecognitionException {
		ReturnStatementContext _localctx = new ReturnStatementContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_returnStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(174);
			match(RETURN);
			setState(175);
			expression();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentContext extends ParserRuleContext {
		public VariableNameContext variableName() {
			return getRuleContext(VariableNameContext.class,0);
		}
		public TerminalNode EQUALS() { return getToken(WebLangParser.EQUALS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public AssignmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterAssignment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitAssignment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitAssignment(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignmentContext assignment() throws RecognitionException {
		AssignmentContext _localctx = new AssignmentContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_assignment);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(177);
			variableName();
			setState(178);
			match(EQUALS);
			setState(179);
			expression();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ListLiteralContext extends ParserRuleContext {
		public TerminalNode LEFT_BRACKET() { return getToken(WebLangParser.LEFT_BRACKET, 0); }
		public TerminalNode RIGHT_BRACKET() { return getToken(WebLangParser.RIGHT_BRACKET, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(WebLangParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(WebLangParser.COMMA, i);
		}
		public ListLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listLiteral; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterListLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitListLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitListLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListLiteralContext listLiteral() throws RecognitionException {
		ListLiteralContext _localctx = new ListLiteralContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_listLiteral);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(181);
			match(LEFT_BRACKET);
			setState(193);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 63261501015723800L) != 0) || ((((_la - 74)) & ~0x3f) == 0 && ((1L << (_la - 74)) & 229397L) != 0)) {
				{
				setState(182);
				expression();
				setState(187);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(183);
						match(COMMA);
						setState(184);
						expression();
						}
						} 
					}
					setState(189);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
				}
				setState(191);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(190);
					match(COMMA);
					}
				}

				}
			}

			setState(195);
			match(RIGHT_BRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DictLiteralContext extends ParserRuleContext {
		public TerminalNode LEFT_BRACE() { return getToken(WebLangParser.LEFT_BRACE, 0); }
		public TerminalNode RIGHT_BRACE() { return getToken(WebLangParser.RIGHT_BRACE, 0); }
		public List<KeyValuePairContext> keyValuePair() {
			return getRuleContexts(KeyValuePairContext.class);
		}
		public KeyValuePairContext keyValuePair(int i) {
			return getRuleContext(KeyValuePairContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(WebLangParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(WebLangParser.COMMA, i);
		}
		public DictLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dictLiteral; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterDictLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitDictLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitDictLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DictLiteralContext dictLiteral() throws RecognitionException {
		DictLiteralContext _localctx = new DictLiteralContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_dictLiteral);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(197);
			match(LEFT_BRACE);
			setState(209);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 63261501015719952L) != 0) || _la==STRING || _la==IDENTIFIER) {
				{
				setState(198);
				keyValuePair();
				setState(203);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,9,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(199);
						match(COMMA);
						setState(200);
						keyValuePair();
						}
						} 
					}
					setState(205);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,9,_ctx);
				}
				setState(207);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(206);
					match(COMMA);
					}
				}

				}
			}

			setState(211);
			match(RIGHT_BRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class KeyValuePairContext extends ParserRuleContext {
		public DictKeyContext dictKey() {
			return getRuleContext(DictKeyContext.class,0);
		}
		public TerminalNode COLON() { return getToken(WebLangParser.COLON, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public KeyValuePairContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_keyValuePair; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterKeyValuePair(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitKeyValuePair(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitKeyValuePair(this);
			else return visitor.visitChildren(this);
		}
	}

	public final KeyValuePairContext keyValuePair() throws RecognitionException {
		KeyValuePairContext _localctx = new KeyValuePairContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_keyValuePair);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(213);
			dictKey();
			setState(214);
			match(COLON);
			setState(215);
			expression();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DictKeyContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(WebLangParser.STRING, 0); }
		public VariableNameContext variableName() {
			return getRuleContext(VariableNameContext.class,0);
		}
		public DictKeyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dictKey; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterDictKey(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitDictKey(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitDictKey(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DictKeyContext dictKey() throws RecognitionException {
		DictKeyContext _localctx = new DictKeyContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_dictKey);
		try {
			setState(219);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case STRING:
				enterOuterAlt(_localctx, 1);
				{
				setState(217);
				match(STRING);
				}
				break;
			case APP:
			case CLASS:
			case ID:
			case TYPE:
			case VALUE:
			case NAME:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 2);
				{
				setState(218);
				variableName();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionCallContext extends ParserRuleContext {
		public CallableNameContext callableName() {
			return getRuleContext(CallableNameContext.class,0);
		}
		public TerminalNode LEFT_PAREN() { return getToken(WebLangParser.LEFT_PAREN, 0); }
		public TerminalNode RIGHT_PAREN() { return getToken(WebLangParser.RIGHT_PAREN, 0); }
		public ArgumentListContext argumentList() {
			return getRuleContext(ArgumentListContext.class,0);
		}
		public FunctionCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionCall; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterFunctionCall(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitFunctionCall(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitFunctionCall(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionCallContext functionCall() throws RecognitionException {
		FunctionCallContext _localctx = new FunctionCallContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_functionCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(221);
			callableName();
			setState(222);
			match(LEFT_PAREN);
			setState(224);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 63261501015723800L) != 0) || ((((_la - 74)) & ~0x3f) == 0 && ((1L << (_la - 74)) & 229397L) != 0)) {
				{
				setState(223);
				argumentList();
				}
			}

			setState(226);
			match(RIGHT_PAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CallableNameContext extends ParserRuleContext {
		public TerminalNode RENDER_TEMPLATE() { return getToken(WebLangParser.RENDER_TEMPLATE, 0); }
		public TerminalNode FLASK() { return getToken(WebLangParser.FLASK, 0); }
		public VariableAccessContext variableAccess() {
			return getRuleContext(VariableAccessContext.class,0);
		}
		public CallableNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_callableName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterCallableName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitCallableName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitCallableName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CallableNameContext callableName() throws RecognitionException {
		CallableNameContext _localctx = new CallableNameContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_callableName);
		try {
			setState(231);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case RENDER_TEMPLATE:
				enterOuterAlt(_localctx, 1);
				{
				setState(228);
				match(RENDER_TEMPLATE);
				}
				break;
			case FLASK:
				enterOuterAlt(_localctx, 2);
				{
				setState(229);
				match(FLASK);
				}
				break;
			case APP:
			case CLASS:
			case ID:
			case TYPE:
			case VALUE:
			case NAME:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 3);
				{
				setState(230);
				variableAccess();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentListContext extends ParserRuleContext {
		public List<ArgumentContext> argument() {
			return getRuleContexts(ArgumentContext.class);
		}
		public ArgumentContext argument(int i) {
			return getRuleContext(ArgumentContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(WebLangParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(WebLangParser.COMMA, i);
		}
		public ArgumentListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argumentList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterArgumentList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitArgumentList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitArgumentList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentListContext argumentList() throws RecognitionException {
		ArgumentListContext _localctx = new ArgumentListContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_argumentList);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(233);
			argument();
			setState(238);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,15,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(234);
					match(COMMA);
					setState(235);
					argument();
					}
					} 
				}
				setState(240);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,15,_ctx);
			}
			setState(242);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(241);
				match(COMMA);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentContext extends ParserRuleContext {
		public VariableNameContext variableName() {
			return getRuleContext(VariableNameContext.class,0);
		}
		public TerminalNode EQUALS() { return getToken(WebLangParser.EQUALS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ArgumentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argument; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterArgument(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitArgument(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitArgument(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentContext argument() throws RecognitionException {
		ArgumentContext _localctx = new ArgumentContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_argument);
		try {
			setState(249);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,17,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(244);
				variableName();
				setState(245);
				match(EQUALS);
				setState(246);
				expression();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(248);
				expression();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public ComparisonExpressionContext comparisonExpression() {
			return getRuleContext(ComparisonExpressionContext.class,0);
		}
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		ExpressionContext _localctx = new ExpressionContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_expression);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(251);
			comparisonExpression();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComparisonExpressionContext extends ParserRuleContext {
		public List<AdditiveExpressionContext> additiveExpression() {
			return getRuleContexts(AdditiveExpressionContext.class);
		}
		public AdditiveExpressionContext additiveExpression(int i) {
			return getRuleContext(AdditiveExpressionContext.class,i);
		}
		public TerminalNode EQUAL_EQUAL() { return getToken(WebLangParser.EQUAL_EQUAL, 0); }
		public TerminalNode NOT_EQUAL() { return getToken(WebLangParser.NOT_EQUAL, 0); }
		public TerminalNode LESS_EQUAL() { return getToken(WebLangParser.LESS_EQUAL, 0); }
		public TerminalNode GREATER_EQUAL() { return getToken(WebLangParser.GREATER_EQUAL, 0); }
		public TerminalNode TAG_OPEN() { return getToken(WebLangParser.TAG_OPEN, 0); }
		public TerminalNode TAG_CLOSE() { return getToken(WebLangParser.TAG_CLOSE, 0); }
		public ComparisonExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_comparisonExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterComparisonExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitComparisonExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitComparisonExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComparisonExpressionContext comparisonExpression() throws RecognitionException {
		ComparisonExpressionContext _localctx = new ComparisonExpressionContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_comparisonExpression);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(253);
			additiveExpression();
			setState(256);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,18,_ctx) ) {
			case 1:
				{
				setState(254);
				_la = _input.LA(1);
				if ( !(((((_la - 25)) & ~0x3f) == 0 && ((1L << (_la - 25)) & 263882790666243L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(255);
				additiveExpression();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AdditiveExpressionContext extends ParserRuleContext {
		public List<MultiplicativeExpressionContext> multiplicativeExpression() {
			return getRuleContexts(MultiplicativeExpressionContext.class);
		}
		public MultiplicativeExpressionContext multiplicativeExpression(int i) {
			return getRuleContext(MultiplicativeExpressionContext.class,i);
		}
		public List<TerminalNode> PLUS() { return getTokens(WebLangParser.PLUS); }
		public TerminalNode PLUS(int i) {
			return getToken(WebLangParser.PLUS, i);
		}
		public List<TerminalNode> MINUS() { return getTokens(WebLangParser.MINUS); }
		public TerminalNode MINUS(int i) {
			return getToken(WebLangParser.MINUS, i);
		}
		public AdditiveExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_additiveExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterAdditiveExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitAdditiveExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitAdditiveExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AdditiveExpressionContext additiveExpression() throws RecognitionException {
		AdditiveExpressionContext _localctx = new AdditiveExpressionContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_additiveExpression);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(258);
			multiplicativeExpression();
			setState(263);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==PLUS || _la==MINUS) {
				{
				{
				setState(259);
				_la = _input.LA(1);
				if ( !(_la==PLUS || _la==MINUS) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(260);
				multiplicativeExpression();
				}
				}
				setState(265);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MultiplicativeExpressionContext extends ParserRuleContext {
		public List<PrimaryExpressionContext> primaryExpression() {
			return getRuleContexts(PrimaryExpressionContext.class);
		}
		public PrimaryExpressionContext primaryExpression(int i) {
			return getRuleContext(PrimaryExpressionContext.class,i);
		}
		public List<TerminalNode> STAR() { return getTokens(WebLangParser.STAR); }
		public TerminalNode STAR(int i) {
			return getToken(WebLangParser.STAR, i);
		}
		public List<TerminalNode> SLASH() { return getTokens(WebLangParser.SLASH); }
		public TerminalNode SLASH(int i) {
			return getToken(WebLangParser.SLASH, i);
		}
		public MultiplicativeExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_multiplicativeExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterMultiplicativeExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitMultiplicativeExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitMultiplicativeExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MultiplicativeExpressionContext multiplicativeExpression() throws RecognitionException {
		MultiplicativeExpressionContext _localctx = new MultiplicativeExpressionContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_multiplicativeExpression);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(266);
			primaryExpression();
			setState(271);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==STAR || _la==SLASH) {
				{
				{
				setState(267);
				_la = _input.LA(1);
				if ( !(_la==STAR || _la==SLASH) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(268);
				primaryExpression();
				}
				}
				setState(273);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrimaryExpressionContext extends ParserRuleContext {
		public LiteralContext literal() {
			return getRuleContext(LiteralContext.class,0);
		}
		public ListLiteralContext listLiteral() {
			return getRuleContext(ListLiteralContext.class,0);
		}
		public DictLiteralContext dictLiteral() {
			return getRuleContext(DictLiteralContext.class,0);
		}
		public FunctionCallContext functionCall() {
			return getRuleContext(FunctionCallContext.class,0);
		}
		public VariableAccessContext variableAccess() {
			return getRuleContext(VariableAccessContext.class,0);
		}
		public TerminalNode LEFT_PAREN() { return getToken(WebLangParser.LEFT_PAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RIGHT_PAREN() { return getToken(WebLangParser.RIGHT_PAREN, 0); }
		public PrimaryExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_primaryExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterPrimaryExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitPrimaryExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitPrimaryExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrimaryExpressionContext primaryExpression() throws RecognitionException {
		PrimaryExpressionContext _localctx = new PrimaryExpressionContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_primaryExpression);
		try {
			setState(283);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,21,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(274);
				literal();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(275);
				listLiteral();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(276);
				dictLiteral();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(277);
				functionCall();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(278);
				variableAccess();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(279);
				match(LEFT_PAREN);
				setState(280);
				expression();
				setState(281);
				match(RIGHT_PAREN);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LiteralContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(WebLangParser.STRING, 0); }
		public TerminalNode NUMBER() { return getToken(WebLangParser.NUMBER, 0); }
		public TerminalNode TRUE() { return getToken(WebLangParser.TRUE, 0); }
		public TerminalNode FALSE() { return getToken(WebLangParser.FALSE, 0); }
		public TerminalNode NONE() { return getToken(WebLangParser.NONE, 0); }
		public LiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_literal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LiteralContext literal() throws RecognitionException {
		LiteralContext _localctx = new LiteralContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_literal);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(285);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 3584L) != 0) || _la==STRING || _la==NUMBER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VariableAccessContext extends ParserRuleContext {
		public List<VariableNameContext> variableName() {
			return getRuleContexts(VariableNameContext.class);
		}
		public VariableNameContext variableName(int i) {
			return getRuleContext(VariableNameContext.class,i);
		}
		public List<TerminalNode> DOT() { return getTokens(WebLangParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(WebLangParser.DOT, i);
		}
		public VariableAccessContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableAccess; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterVariableAccess(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitVariableAccess(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitVariableAccess(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableAccessContext variableAccess() throws RecognitionException {
		VariableAccessContext _localctx = new VariableAccessContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_variableAccess);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(287);
			variableName();
			setState(292);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==DOT) {
				{
				{
				setState(288);
				match(DOT);
				setState(289);
				variableName();
				}
				}
				setState(294);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VariableNameContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(WebLangParser.IDENTIFIER, 0); }
		public TerminalNode APP() { return getToken(WebLangParser.APP, 0); }
		public TerminalNode NAME() { return getToken(WebLangParser.NAME, 0); }
		public TerminalNode VALUE() { return getToken(WebLangParser.VALUE, 0); }
		public TerminalNode TYPE() { return getToken(WebLangParser.TYPE, 0); }
		public TerminalNode ID() { return getToken(WebLangParser.ID, 0); }
		public TerminalNode CLASS() { return getToken(WebLangParser.CLASS, 0); }
		public VariableNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterVariableName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitVariableName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitVariableName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableNameContext variableName() throws RecognitionException {
		VariableNameContext _localctx = new VariableNameContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_variableName);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(295);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 63261501015719952L) != 0) || _la==IDENTIFIER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlElementContext extends ParserRuleContext {
		public NormalHtmlElementContext normalHtmlElement() {
			return getRuleContext(NormalHtmlElementContext.class,0);
		}
		public SelfClosingTagContext selfClosingTag() {
			return getRuleContext(SelfClosingTagContext.class,0);
		}
		public HtmlElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlElement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterHtmlElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitHtmlElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitHtmlElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlElementContext htmlElement() throws RecognitionException {
		HtmlElementContext _localctx = new HtmlElementContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_htmlElement);
		try {
			setState(299);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,23,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(297);
				normalHtmlElement();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(298);
				selfClosingTag();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NormalHtmlElementContext extends ParserRuleContext {
		public OpenTagContext openTag() {
			return getRuleContext(OpenTagContext.class,0);
		}
		public CloseTagContext closeTag() {
			return getRuleContext(CloseTagContext.class,0);
		}
		public List<HtmlContentContext> htmlContent() {
			return getRuleContexts(HtmlContentContext.class);
		}
		public HtmlContentContext htmlContent(int i) {
			return getRuleContext(HtmlContentContext.class,i);
		}
		public NormalHtmlElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_normalHtmlElement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterNormalHtmlElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitNormalHtmlElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitNormalHtmlElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NormalHtmlElementContext normalHtmlElement() throws RecognitionException {
		NormalHtmlElementContext _localctx = new NormalHtmlElementContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_normalHtmlElement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(301);
			openTag();
			setState(305);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -100639232L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 268369923L) != 0)) {
				{
				{
				setState(302);
				htmlContent();
				}
				}
				setState(307);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(308);
			closeTag();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OpenTagContext extends ParserRuleContext {
		public TerminalNode TAG_OPEN() { return getToken(WebLangParser.TAG_OPEN, 0); }
		public TagNameContext tagName() {
			return getRuleContext(TagNameContext.class,0);
		}
		public TerminalNode TAG_CLOSE() { return getToken(WebLangParser.TAG_CLOSE, 0); }
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public OpenTagContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_openTag; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterOpenTag(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitOpenTag(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitOpenTag(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OpenTagContext openTag() throws RecognitionException {
		OpenTagContext _localctx = new OpenTagContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_openTag);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(310);
			match(TAG_OPEN);
			setState(311);
			tagName();
			setState(315);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 46)) & ~0x3f) == 0 && ((1L << (_la - 46)) & 35184372089855L) != 0)) {
				{
				{
				setState(312);
				attribute();
				}
				}
				setState(317);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(318);
			match(TAG_CLOSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CloseTagContext extends ParserRuleContext {
		public TerminalNode TAG_CLOSE_OPEN() { return getToken(WebLangParser.TAG_CLOSE_OPEN, 0); }
		public TagNameContext tagName() {
			return getRuleContext(TagNameContext.class,0);
		}
		public TerminalNode TAG_CLOSE() { return getToken(WebLangParser.TAG_CLOSE, 0); }
		public CloseTagContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_closeTag; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterCloseTag(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitCloseTag(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitCloseTag(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CloseTagContext closeTag() throws RecognitionException {
		CloseTagContext _localctx = new CloseTagContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_closeTag);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(320);
			match(TAG_CLOSE_OPEN);
			setState(321);
			tagName();
			setState(322);
			match(TAG_CLOSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SelfClosingTagContext extends ParserRuleContext {
		public TerminalNode TAG_OPEN() { return getToken(WebLangParser.TAG_OPEN, 0); }
		public TagNameContext tagName() {
			return getRuleContext(TagNameContext.class,0);
		}
		public TerminalNode TAG_SELF_CLOSE() { return getToken(WebLangParser.TAG_SELF_CLOSE, 0); }
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public SelfClosingTagContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selfClosingTag; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterSelfClosingTag(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitSelfClosingTag(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitSelfClosingTag(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SelfClosingTagContext selfClosingTag() throws RecognitionException {
		SelfClosingTagContext _localctx = new SelfClosingTagContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_selfClosingTag);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(324);
			match(TAG_OPEN);
			setState(325);
			tagName();
			setState(329);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 46)) & ~0x3f) == 0 && ((1L << (_la - 46)) & 35184372089855L) != 0)) {
				{
				{
				setState(326);
				attribute();
				}
				}
				setState(331);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(332);
			match(TAG_SELF_CLOSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AttributeContext extends ParserRuleContext {
		public AttributeNameContext attributeName() {
			return getRuleContext(AttributeNameContext.class,0);
		}
		public TerminalNode EQUALS() { return getToken(WebLangParser.EQUALS, 0); }
		public AttributeValueContext attributeValue() {
			return getRuleContext(AttributeValueContext.class,0);
		}
		public AttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attribute; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitAttribute(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AttributeContext attribute() throws RecognitionException {
		AttributeContext _localctx = new AttributeContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_attribute);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(334);
			attributeName();
			setState(335);
			match(EQUALS);
			setState(336);
			attributeValue();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AttributeNameContext extends ParserRuleContext {
		public TerminalNode CLASS() { return getToken(WebLangParser.CLASS, 0); }
		public TerminalNode ID() { return getToken(WebLangParser.ID, 0); }
		public TerminalNode HREF() { return getToken(WebLangParser.HREF, 0); }
		public TerminalNode SRC() { return getToken(WebLangParser.SRC, 0); }
		public TerminalNode ALT() { return getToken(WebLangParser.ALT, 0); }
		public TerminalNode METHOD() { return getToken(WebLangParser.METHOD, 0); }
		public TerminalNode ACTION() { return getToken(WebLangParser.ACTION, 0); }
		public TerminalNode TYPE() { return getToken(WebLangParser.TYPE, 0); }
		public TerminalNode VALUE() { return getToken(WebLangParser.VALUE, 0); }
		public TerminalNode NAME() { return getToken(WebLangParser.NAME, 0); }
		public TerminalNode IDENTIFIER() { return getToken(WebLangParser.IDENTIFIER, 0); }
		public AttributeNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attributeName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterAttributeName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitAttributeName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitAttributeName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AttributeNameContext attributeName() throws RecognitionException {
		AttributeNameContext _localctx = new AttributeNameContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_attributeName);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(338);
			_la = _input.LA(1);
			if ( !(((((_la - 46)) & ~0x3f) == 0 && ((1L << (_la - 46)) & 35184372089855L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AttributeValueContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(WebLangParser.STRING, 0); }
		public TerminalNode NUMBER() { return getToken(WebLangParser.NUMBER, 0); }
		public VariableAccessContext variableAccess() {
			return getRuleContext(VariableAccessContext.class,0);
		}
		public AttributeValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attributeValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterAttributeValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitAttributeValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitAttributeValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AttributeValueContext attributeValue() throws RecognitionException {
		AttributeValueContext _localctx = new AttributeValueContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_attributeValue);
		try {
			setState(343);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case STRING:
				enterOuterAlt(_localctx, 1);
				{
				setState(340);
				match(STRING);
				}
				break;
			case NUMBER:
				enterOuterAlt(_localctx, 2);
				{
				setState(341);
				match(NUMBER);
				}
				break;
			case APP:
			case CLASS:
			case ID:
			case TYPE:
			case VALUE:
			case NAME:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 3);
				{
				setState(342);
				variableAccess();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlContentContext extends ParserRuleContext {
		public HtmlElementContext htmlElement() {
			return getRuleContext(HtmlElementContext.class,0);
		}
		public CssBlockContext cssBlock() {
			return getRuleContext(CssBlockContext.class,0);
		}
		public JinjaStatementContext jinjaStatement() {
			return getRuleContext(JinjaStatementContext.class,0);
		}
		public JinjaExpressionContext jinjaExpression() {
			return getRuleContext(JinjaExpressionContext.class,0);
		}
		public HtmlTextContext htmlText() {
			return getRuleContext(HtmlTextContext.class,0);
		}
		public HtmlContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlContent; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterHtmlContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitHtmlContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitHtmlContent(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlContentContext htmlContent() throws RecognitionException {
		HtmlContentContext _localctx = new HtmlContentContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_htmlContent);
		try {
			setState(350);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,28,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(345);
				htmlElement();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(346);
				cssBlock();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(347);
				jinjaStatement();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(348);
				jinjaExpression();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(349);
				htmlText();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlTextContext extends ParserRuleContext {
		public List<HtmlTextAtomContext> htmlTextAtom() {
			return getRuleContexts(HtmlTextAtomContext.class);
		}
		public HtmlTextAtomContext htmlTextAtom(int i) {
			return getRuleContext(HtmlTextAtomContext.class,i);
		}
		public HtmlTextContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlText; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterHtmlText(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitHtmlText(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitHtmlText(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlTextContext htmlText() throws RecognitionException {
		HtmlTextContext _localctx = new HtmlTextContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_htmlText);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(353); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(352);
					htmlTextAtom();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(355); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,29,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlTextAtomContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(WebLangParser.IDENTIFIER, 0); }
		public TerminalNode STRING() { return getToken(WebLangParser.STRING, 0); }
		public TerminalNode NUMBER() { return getToken(WebLangParser.NUMBER, 0); }
		public LiteralKeywordContext literalKeyword() {
			return getRuleContext(LiteralKeywordContext.class,0);
		}
		public HtmlKeywordContext htmlKeyword() {
			return getRuleContext(HtmlKeywordContext.class,0);
		}
		public CssKeywordContext cssKeyword() {
			return getRuleContext(CssKeywordContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(WebLangParser.COMMA, 0); }
		public TerminalNode COLON() { return getToken(WebLangParser.COLON, 0); }
		public TerminalNode SEMICOLON() { return getToken(WebLangParser.SEMICOLON, 0); }
		public TerminalNode DOT() { return getToken(WebLangParser.DOT, 0); }
		public TerminalNode EQUALS() { return getToken(WebLangParser.EQUALS, 0); }
		public TerminalNode PLUS() { return getToken(WebLangParser.PLUS, 0); }
		public TerminalNode MINUS() { return getToken(WebLangParser.MINUS, 0); }
		public TerminalNode STAR() { return getToken(WebLangParser.STAR, 0); }
		public TerminalNode SLASH() { return getToken(WebLangParser.SLASH, 0); }
		public HtmlTextAtomContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlTextAtom; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterHtmlTextAtom(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitHtmlTextAtom(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitHtmlTextAtom(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlTextAtomContext htmlTextAtom() throws RecognitionException {
		HtmlTextAtomContext _localctx = new HtmlTextAtomContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_htmlTextAtom);
		try {
			setState(372);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(357);
				match(IDENTIFIER);
				}
				break;
			case STRING:
				enterOuterAlt(_localctx, 2);
				{
				setState(358);
				match(STRING);
				}
				break;
			case NUMBER:
				enterOuterAlt(_localctx, 3);
				{
				setState(359);
				match(NUMBER);
				}
				break;
			case TRUE:
			case FALSE:
			case NONE:
				enterOuterAlt(_localctx, 4);
				{
				setState(360);
				literalKeyword();
				}
				break;
			case HTML:
			case HEAD:
			case BODY:
			case TITLE:
			case DIV:
			case H1:
			case H2:
			case P:
			case UL:
			case LI:
			case A:
			case IMG:
			case FORM:
			case INPUT:
			case BUTTON:
			case TABLE:
			case TR:
			case TD:
			case TH:
			case CLASS:
			case ID:
			case HREF:
			case SRC:
			case ALT:
			case METHOD:
			case ACTION:
			case TYPE:
			case VALUE:
			case NAME:
				enterOuterAlt(_localctx, 5);
				{
				setState(361);
				htmlKeyword();
				}
				break;
			case STYLE:
			case COLOR:
			case BACKGROUND:
			case FONT_SIZE:
			case MARGIN:
			case PADDING:
			case BORDER:
			case PX:
			case EM:
			case REM:
				enterOuterAlt(_localctx, 6);
				{
				setState(362);
				cssKeyword();
				}
				break;
			case COMMA:
				enterOuterAlt(_localctx, 7);
				{
				setState(363);
				match(COMMA);
				}
				break;
			case COLON:
				enterOuterAlt(_localctx, 8);
				{
				setState(364);
				match(COLON);
				}
				break;
			case SEMICOLON:
				enterOuterAlt(_localctx, 9);
				{
				setState(365);
				match(SEMICOLON);
				}
				break;
			case DOT:
				enterOuterAlt(_localctx, 10);
				{
				setState(366);
				match(DOT);
				}
				break;
			case EQUALS:
				enterOuterAlt(_localctx, 11);
				{
				setState(367);
				match(EQUALS);
				}
				break;
			case PLUS:
				enterOuterAlt(_localctx, 12);
				{
				setState(368);
				match(PLUS);
				}
				break;
			case MINUS:
				enterOuterAlt(_localctx, 13);
				{
				setState(369);
				match(MINUS);
				}
				break;
			case STAR:
				enterOuterAlt(_localctx, 14);
				{
				setState(370);
				match(STAR);
				}
				break;
			case SLASH:
				enterOuterAlt(_localctx, 15);
				{
				setState(371);
				match(SLASH);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TagNameContext extends ParserRuleContext {
		public TerminalNode HTML() { return getToken(WebLangParser.HTML, 0); }
		public TerminalNode HEAD() { return getToken(WebLangParser.HEAD, 0); }
		public TerminalNode BODY() { return getToken(WebLangParser.BODY, 0); }
		public TerminalNode TITLE() { return getToken(WebLangParser.TITLE, 0); }
		public TerminalNode DIV() { return getToken(WebLangParser.DIV, 0); }
		public TerminalNode H1() { return getToken(WebLangParser.H1, 0); }
		public TerminalNode H2() { return getToken(WebLangParser.H2, 0); }
		public TerminalNode P() { return getToken(WebLangParser.P, 0); }
		public TerminalNode UL() { return getToken(WebLangParser.UL, 0); }
		public TerminalNode LI() { return getToken(WebLangParser.LI, 0); }
		public TerminalNode A() { return getToken(WebLangParser.A, 0); }
		public TerminalNode IMG() { return getToken(WebLangParser.IMG, 0); }
		public TerminalNode FORM() { return getToken(WebLangParser.FORM, 0); }
		public TerminalNode INPUT() { return getToken(WebLangParser.INPUT, 0); }
		public TerminalNode BUTTON() { return getToken(WebLangParser.BUTTON, 0); }
		public TerminalNode TABLE() { return getToken(WebLangParser.TABLE, 0); }
		public TerminalNode TR() { return getToken(WebLangParser.TR, 0); }
		public TerminalNode TD() { return getToken(WebLangParser.TD, 0); }
		public TerminalNode TH() { return getToken(WebLangParser.TH, 0); }
		public TerminalNode STYLE() { return getToken(WebLangParser.STYLE, 0); }
		public TerminalNode IDENTIFIER() { return getToken(WebLangParser.IDENTIFIER, 0); }
		public TagNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tagName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterTagName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitTagName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitTagName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TagNameContext tagName() throws RecognitionException {
		TagNameContext _localctx = new TagNameContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_tagName);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(374);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 72127962647887872L) != 0) || _la==IDENTIFIER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlKeywordContext extends ParserRuleContext {
		public TerminalNode HTML() { return getToken(WebLangParser.HTML, 0); }
		public TerminalNode HEAD() { return getToken(WebLangParser.HEAD, 0); }
		public TerminalNode BODY() { return getToken(WebLangParser.BODY, 0); }
		public TerminalNode TITLE() { return getToken(WebLangParser.TITLE, 0); }
		public TerminalNode DIV() { return getToken(WebLangParser.DIV, 0); }
		public TerminalNode H1() { return getToken(WebLangParser.H1, 0); }
		public TerminalNode H2() { return getToken(WebLangParser.H2, 0); }
		public TerminalNode P() { return getToken(WebLangParser.P, 0); }
		public TerminalNode UL() { return getToken(WebLangParser.UL, 0); }
		public TerminalNode LI() { return getToken(WebLangParser.LI, 0); }
		public TerminalNode A() { return getToken(WebLangParser.A, 0); }
		public TerminalNode IMG() { return getToken(WebLangParser.IMG, 0); }
		public TerminalNode FORM() { return getToken(WebLangParser.FORM, 0); }
		public TerminalNode INPUT() { return getToken(WebLangParser.INPUT, 0); }
		public TerminalNode BUTTON() { return getToken(WebLangParser.BUTTON, 0); }
		public TerminalNode TABLE() { return getToken(WebLangParser.TABLE, 0); }
		public TerminalNode TR() { return getToken(WebLangParser.TR, 0); }
		public TerminalNode TD() { return getToken(WebLangParser.TD, 0); }
		public TerminalNode TH() { return getToken(WebLangParser.TH, 0); }
		public TerminalNode CLASS() { return getToken(WebLangParser.CLASS, 0); }
		public TerminalNode ID() { return getToken(WebLangParser.ID, 0); }
		public TerminalNode HREF() { return getToken(WebLangParser.HREF, 0); }
		public TerminalNode SRC() { return getToken(WebLangParser.SRC, 0); }
		public TerminalNode ALT() { return getToken(WebLangParser.ALT, 0); }
		public TerminalNode METHOD() { return getToken(WebLangParser.METHOD, 0); }
		public TerminalNode ACTION() { return getToken(WebLangParser.ACTION, 0); }
		public TerminalNode TYPE() { return getToken(WebLangParser.TYPE, 0); }
		public TerminalNode VALUE() { return getToken(WebLangParser.VALUE, 0); }
		public TerminalNode NAME() { return getToken(WebLangParser.NAME, 0); }
		public HtmlKeywordContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlKeyword; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterHtmlKeyword(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitHtmlKeyword(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitHtmlKeyword(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlKeywordContext htmlKeyword() throws RecognitionException {
		HtmlKeywordContext _localctx = new HtmlKeywordContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_htmlKeyword);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(376);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 72057593903710208L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JinjaStatementContext extends ParserRuleContext {
		public JinjaForContext jinjaFor() {
			return getRuleContext(JinjaForContext.class,0);
		}
		public JinjaIfContext jinjaIf() {
			return getRuleContext(JinjaIfContext.class,0);
		}
		public JinjaStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jinjaStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterJinjaStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitJinjaStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitJinjaStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JinjaStatementContext jinjaStatement() throws RecognitionException {
		JinjaStatementContext _localctx = new JinjaStatementContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_jinjaStatement);
		try {
			setState(380);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,31,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(378);
				jinjaFor();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(379);
				jinjaIf();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JinjaExpressionContext extends ParserRuleContext {
		public TerminalNode JINJA_EXPR_OPEN() { return getToken(WebLangParser.JINJA_EXPR_OPEN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode JINJA_EXPR_CLOSE() { return getToken(WebLangParser.JINJA_EXPR_CLOSE, 0); }
		public JinjaExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jinjaExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterJinjaExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitJinjaExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitJinjaExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JinjaExpressionContext jinjaExpression() throws RecognitionException {
		JinjaExpressionContext _localctx = new JinjaExpressionContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_jinjaExpression);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(382);
			match(JINJA_EXPR_OPEN);
			setState(383);
			expression();
			setState(384);
			match(JINJA_EXPR_CLOSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JinjaForContext extends ParserRuleContext {
		public TerminalNode JINJA_STMT_OPEN() { return getToken(WebLangParser.JINJA_STMT_OPEN, 0); }
		public TerminalNode FOR() { return getToken(WebLangParser.FOR, 0); }
		public VariableNameContext variableName() {
			return getRuleContext(VariableNameContext.class,0);
		}
		public TerminalNode IN() { return getToken(WebLangParser.IN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode JINJA_STMT_CLOSE() { return getToken(WebLangParser.JINJA_STMT_CLOSE, 0); }
		public JinjaEndForContext jinjaEndFor() {
			return getRuleContext(JinjaEndForContext.class,0);
		}
		public List<HtmlContentContext> htmlContent() {
			return getRuleContexts(HtmlContentContext.class);
		}
		public HtmlContentContext htmlContent(int i) {
			return getRuleContext(HtmlContentContext.class,i);
		}
		public JinjaForContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jinjaFor; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterJinjaFor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitJinjaFor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitJinjaFor(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JinjaForContext jinjaFor() throws RecognitionException {
		JinjaForContext _localctx = new JinjaForContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_jinjaFor);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(386);
			match(JINJA_STMT_OPEN);
			setState(387);
			match(FOR);
			setState(388);
			variableName();
			setState(389);
			match(IN);
			setState(390);
			expression();
			setState(391);
			match(JINJA_STMT_CLOSE);
			setState(395);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,32,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(392);
					htmlContent();
					}
					} 
				}
				setState(397);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,32,_ctx);
			}
			setState(398);
			jinjaEndFor();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JinjaIfContext extends ParserRuleContext {
		public TerminalNode JINJA_STMT_OPEN() { return getToken(WebLangParser.JINJA_STMT_OPEN, 0); }
		public TerminalNode IF() { return getToken(WebLangParser.IF, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode JINJA_STMT_CLOSE() { return getToken(WebLangParser.JINJA_STMT_CLOSE, 0); }
		public JinjaEndIfContext jinjaEndIf() {
			return getRuleContext(JinjaEndIfContext.class,0);
		}
		public List<HtmlContentContext> htmlContent() {
			return getRuleContexts(HtmlContentContext.class);
		}
		public HtmlContentContext htmlContent(int i) {
			return getRuleContext(HtmlContentContext.class,i);
		}
		public JinjaElseContext jinjaElse() {
			return getRuleContext(JinjaElseContext.class,0);
		}
		public JinjaIfContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jinjaIf; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterJinjaIf(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitJinjaIf(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitJinjaIf(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JinjaIfContext jinjaIf() throws RecognitionException {
		JinjaIfContext _localctx = new JinjaIfContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_jinjaIf);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(400);
			match(JINJA_STMT_OPEN);
			setState(401);
			match(IF);
			setState(402);
			expression();
			setState(403);
			match(JINJA_STMT_CLOSE);
			setState(407);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,33,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(404);
					htmlContent();
					}
					} 
				}
				setState(409);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,33,_ctx);
			}
			setState(411);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,34,_ctx) ) {
			case 1:
				{
				setState(410);
				jinjaElse();
				}
				break;
			}
			setState(413);
			jinjaEndIf();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JinjaElseContext extends ParserRuleContext {
		public TerminalNode JINJA_STMT_OPEN() { return getToken(WebLangParser.JINJA_STMT_OPEN, 0); }
		public TerminalNode ELSE() { return getToken(WebLangParser.ELSE, 0); }
		public TerminalNode JINJA_STMT_CLOSE() { return getToken(WebLangParser.JINJA_STMT_CLOSE, 0); }
		public List<HtmlContentContext> htmlContent() {
			return getRuleContexts(HtmlContentContext.class);
		}
		public HtmlContentContext htmlContent(int i) {
			return getRuleContext(HtmlContentContext.class,i);
		}
		public JinjaElseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jinjaElse; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterJinjaElse(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitJinjaElse(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitJinjaElse(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JinjaElseContext jinjaElse() throws RecognitionException {
		JinjaElseContext _localctx = new JinjaElseContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_jinjaElse);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(415);
			match(JINJA_STMT_OPEN);
			setState(416);
			match(ELSE);
			setState(417);
			match(JINJA_STMT_CLOSE);
			setState(421);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,35,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(418);
					htmlContent();
					}
					} 
				}
				setState(423);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,35,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JinjaEndForContext extends ParserRuleContext {
		public TerminalNode JINJA_STMT_OPEN() { return getToken(WebLangParser.JINJA_STMT_OPEN, 0); }
		public TerminalNode ENDFOR() { return getToken(WebLangParser.ENDFOR, 0); }
		public TerminalNode JINJA_STMT_CLOSE() { return getToken(WebLangParser.JINJA_STMT_CLOSE, 0); }
		public JinjaEndForContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jinjaEndFor; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterJinjaEndFor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitJinjaEndFor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitJinjaEndFor(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JinjaEndForContext jinjaEndFor() throws RecognitionException {
		JinjaEndForContext _localctx = new JinjaEndForContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_jinjaEndFor);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(424);
			match(JINJA_STMT_OPEN);
			setState(425);
			match(ENDFOR);
			setState(426);
			match(JINJA_STMT_CLOSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JinjaEndIfContext extends ParserRuleContext {
		public TerminalNode JINJA_STMT_OPEN() { return getToken(WebLangParser.JINJA_STMT_OPEN, 0); }
		public TerminalNode ENDIF() { return getToken(WebLangParser.ENDIF, 0); }
		public TerminalNode JINJA_STMT_CLOSE() { return getToken(WebLangParser.JINJA_STMT_CLOSE, 0); }
		public JinjaEndIfContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jinjaEndIf; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterJinjaEndIf(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitJinjaEndIf(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitJinjaEndIf(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JinjaEndIfContext jinjaEndIf() throws RecognitionException {
		JinjaEndIfContext _localctx = new JinjaEndIfContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_jinjaEndIf);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(428);
			match(JINJA_STMT_OPEN);
			setState(429);
			match(ENDIF);
			setState(430);
			match(JINJA_STMT_CLOSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CssBlockContext extends ParserRuleContext {
		public TerminalNode TAG_OPEN() { return getToken(WebLangParser.TAG_OPEN, 0); }
		public List<TerminalNode> STYLE() { return getTokens(WebLangParser.STYLE); }
		public TerminalNode STYLE(int i) {
			return getToken(WebLangParser.STYLE, i);
		}
		public List<TerminalNode> TAG_CLOSE() { return getTokens(WebLangParser.TAG_CLOSE); }
		public TerminalNode TAG_CLOSE(int i) {
			return getToken(WebLangParser.TAG_CLOSE, i);
		}
		public TerminalNode TAG_CLOSE_OPEN() { return getToken(WebLangParser.TAG_CLOSE_OPEN, 0); }
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public List<CssRuleContext> cssRule() {
			return getRuleContexts(CssRuleContext.class);
		}
		public CssRuleContext cssRule(int i) {
			return getRuleContext(CssRuleContext.class,i);
		}
		public CssBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterCssBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitCssBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitCssBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssBlockContext cssBlock() throws RecognitionException {
		CssBlockContext _localctx = new CssBlockContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_cssBlock);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(432);
			match(TAG_OPEN);
			setState(433);
			match(STYLE);
			setState(437);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 46)) & ~0x3f) == 0 && ((1L << (_la - 46)) & 35184372089855L) != 0)) {
				{
				{
				setState(434);
				attribute();
				}
				}
				setState(439);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(440);
			match(TAG_CLOSE);
			setState(444);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 72127962647887872L) != 0) || ((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 8421377L) != 0)) {
				{
				{
				setState(441);
				cssRule();
				}
				}
				setState(446);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(447);
			match(TAG_CLOSE_OPEN);
			setState(448);
			match(STYLE);
			setState(449);
			match(TAG_CLOSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CssRuleContext extends ParserRuleContext {
		public CssSelectorContext cssSelector() {
			return getRuleContext(CssSelectorContext.class,0);
		}
		public TerminalNode LEFT_BRACE() { return getToken(WebLangParser.LEFT_BRACE, 0); }
		public TerminalNode RIGHT_BRACE() { return getToken(WebLangParser.RIGHT_BRACE, 0); }
		public List<CssDeclarationContext> cssDeclaration() {
			return getRuleContexts(CssDeclarationContext.class);
		}
		public CssDeclarationContext cssDeclaration(int i) {
			return getRuleContext(CssDeclarationContext.class,i);
		}
		public CssRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssRule; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterCssRule(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitCssRule(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitCssRule(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssRuleContext cssRule() throws RecognitionException {
		CssRuleContext _localctx = new CssRuleContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_cssRule);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(451);
			cssSelector();
			setState(452);
			match(LEFT_BRACE);
			setState(456);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 57)) & ~0x3f) == 0 && ((1L << (_la - 57)) & 17179869247L) != 0)) {
				{
				{
				setState(453);
				cssDeclaration();
				}
				}
				setState(458);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(459);
			match(RIGHT_BRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CssSelectorContext extends ParserRuleContext {
		public TagNameContext tagName() {
			return getRuleContext(TagNameContext.class,0);
		}
		public TerminalNode DOT() { return getToken(WebLangParser.DOT, 0); }
		public TerminalNode IDENTIFIER() { return getToken(WebLangParser.IDENTIFIER, 0); }
		public TerminalNode CSS_ID_SELECTOR() { return getToken(WebLangParser.CSS_ID_SELECTOR, 0); }
		public CssSelectorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssSelector; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterCssSelector(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitCssSelector(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitCssSelector(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssSelectorContext cssSelector() throws RecognitionException {
		CssSelectorContext _localctx = new CssSelectorContext(_ctx, getState());
		enterRule(_localctx, 96, RULE_cssSelector);
		try {
			setState(465);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case HTML:
			case HEAD:
			case BODY:
			case TITLE:
			case DIV:
			case H1:
			case H2:
			case P:
			case UL:
			case LI:
			case A:
			case IMG:
			case FORM:
			case INPUT:
			case BUTTON:
			case TABLE:
			case TR:
			case TD:
			case TH:
			case STYLE:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(461);
				tagName();
				}
				break;
			case DOT:
				enterOuterAlt(_localctx, 2);
				{
				setState(462);
				match(DOT);
				setState(463);
				match(IDENTIFIER);
				}
				break;
			case CSS_ID_SELECTOR:
				enterOuterAlt(_localctx, 3);
				{
				setState(464);
				match(CSS_ID_SELECTOR);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CssDeclarationContext extends ParserRuleContext {
		public CssPropertyContext cssProperty() {
			return getRuleContext(CssPropertyContext.class,0);
		}
		public TerminalNode COLON() { return getToken(WebLangParser.COLON, 0); }
		public CssValueContext cssValue() {
			return getRuleContext(CssValueContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(WebLangParser.SEMICOLON, 0); }
		public CssDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterCssDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitCssDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitCssDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssDeclarationContext cssDeclaration() throws RecognitionException {
		CssDeclarationContext _localctx = new CssDeclarationContext(_ctx, getState());
		enterRule(_localctx, 98, RULE_cssDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(467);
			cssProperty();
			setState(468);
			match(COLON);
			setState(469);
			cssValue();
			setState(470);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CssPropertyContext extends ParserRuleContext {
		public TerminalNode COLOR() { return getToken(WebLangParser.COLOR, 0); }
		public TerminalNode BACKGROUND() { return getToken(WebLangParser.BACKGROUND, 0); }
		public TerminalNode FONT_SIZE() { return getToken(WebLangParser.FONT_SIZE, 0); }
		public TerminalNode MARGIN() { return getToken(WebLangParser.MARGIN, 0); }
		public TerminalNode PADDING() { return getToken(WebLangParser.PADDING, 0); }
		public TerminalNode BORDER() { return getToken(WebLangParser.BORDER, 0); }
		public TerminalNode IDENTIFIER() { return getToken(WebLangParser.IDENTIFIER, 0); }
		public CssPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterCssProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitCssProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitCssProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssPropertyContext cssProperty() throws RecognitionException {
		CssPropertyContext _localctx = new CssPropertyContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_cssProperty);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(472);
			_la = _input.LA(1);
			if ( !(((((_la - 57)) & ~0x3f) == 0 && ((1L << (_la - 57)) & 17179869247L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CssValueContext extends ParserRuleContext {
		public List<CssValueAtomContext> cssValueAtom() {
			return getRuleContexts(CssValueAtomContext.class);
		}
		public CssValueAtomContext cssValueAtom(int i) {
			return getRuleContext(CssValueAtomContext.class,i);
		}
		public CssValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterCssValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitCssValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitCssValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssValueContext cssValue() throws RecognitionException {
		CssValueContext _localctx = new CssValueContext(_ctx, getState());
		enterRule(_localctx, 102, RULE_cssValue);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(475); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(474);
				cssValueAtom();
				}
				}
				setState(477); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( ((((_la - 56)) & ~0x3f) == 0 && ((1L << (_la - 56)) & 60129545215L) != 0) );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CssValueAtomContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(WebLangParser.STRING, 0); }
		public TerminalNode NUMBER() { return getToken(WebLangParser.NUMBER, 0); }
		public CssUnitContext cssUnit() {
			return getRuleContext(CssUnitContext.class,0);
		}
		public TerminalNode IDENTIFIER() { return getToken(WebLangParser.IDENTIFIER, 0); }
		public TerminalNode HEX_COLOR() { return getToken(WebLangParser.HEX_COLOR, 0); }
		public CssKeywordContext cssKeyword() {
			return getRuleContext(CssKeywordContext.class,0);
		}
		public CssValueAtomContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssValueAtom; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterCssValueAtom(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitCssValueAtom(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitCssValueAtom(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssValueAtomContext cssValueAtom() throws RecognitionException {
		CssValueAtomContext _localctx = new CssValueAtomContext(_ctx, getState());
		enterRule(_localctx, 104, RULE_cssValueAtom);
		try {
			setState(487);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case STRING:
				enterOuterAlt(_localctx, 1);
				{
				setState(479);
				match(STRING);
				}
				break;
			case NUMBER:
				enterOuterAlt(_localctx, 2);
				{
				setState(480);
				match(NUMBER);
				setState(482);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,41,_ctx) ) {
				case 1:
					{
					setState(481);
					cssUnit();
					}
					break;
				}
				}
				break;
			case IDENTIFIER:
				enterOuterAlt(_localctx, 3);
				{
				setState(484);
				match(IDENTIFIER);
				}
				break;
			case HEX_COLOR:
				enterOuterAlt(_localctx, 4);
				{
				setState(485);
				match(HEX_COLOR);
				}
				break;
			case STYLE:
			case COLOR:
			case BACKGROUND:
			case FONT_SIZE:
			case MARGIN:
			case PADDING:
			case BORDER:
			case PX:
			case EM:
			case REM:
				enterOuterAlt(_localctx, 5);
				{
				setState(486);
				cssKeyword();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CssUnitContext extends ParserRuleContext {
		public TerminalNode PX() { return getToken(WebLangParser.PX, 0); }
		public TerminalNode EM() { return getToken(WebLangParser.EM, 0); }
		public TerminalNode REM() { return getToken(WebLangParser.REM, 0); }
		public TerminalNode PERCENT() { return getToken(WebLangParser.PERCENT, 0); }
		public CssUnitContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssUnit; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterCssUnit(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitCssUnit(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitCssUnit(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssUnitContext cssUnit() throws RecognitionException {
		CssUnitContext _localctx = new CssUnitContext(_ctx, getState());
		enterRule(_localctx, 106, RULE_cssUnit);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(489);
			_la = _input.LA(1);
			if ( !(((((_la - 63)) & ~0x3f) == 0 && ((1L << (_la - 63)) & 15L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CssKeywordContext extends ParserRuleContext {
		public TerminalNode STYLE() { return getToken(WebLangParser.STYLE, 0); }
		public TerminalNode COLOR() { return getToken(WebLangParser.COLOR, 0); }
		public TerminalNode BACKGROUND() { return getToken(WebLangParser.BACKGROUND, 0); }
		public TerminalNode FONT_SIZE() { return getToken(WebLangParser.FONT_SIZE, 0); }
		public TerminalNode MARGIN() { return getToken(WebLangParser.MARGIN, 0); }
		public TerminalNode PADDING() { return getToken(WebLangParser.PADDING, 0); }
		public TerminalNode BORDER() { return getToken(WebLangParser.BORDER, 0); }
		public TerminalNode PX() { return getToken(WebLangParser.PX, 0); }
		public TerminalNode EM() { return getToken(WebLangParser.EM, 0); }
		public TerminalNode REM() { return getToken(WebLangParser.REM, 0); }
		public CssKeywordContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssKeyword; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterCssKeyword(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitCssKeyword(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitCssKeyword(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssKeywordContext cssKeyword() throws RecognitionException {
		CssKeywordContext _localctx = new CssKeywordContext(_ctx, getState());
		enterRule(_localctx, 108, RULE_cssKeyword);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(491);
			_la = _input.LA(1);
			if ( !(((((_la - 56)) & ~0x3f) == 0 && ((1L << (_la - 56)) & 1023L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LiteralKeywordContext extends ParserRuleContext {
		public TerminalNode TRUE() { return getToken(WebLangParser.TRUE, 0); }
		public TerminalNode FALSE() { return getToken(WebLangParser.FALSE, 0); }
		public TerminalNode NONE() { return getToken(WebLangParser.NONE, 0); }
		public LiteralKeywordContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_literalKeyword; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).enterLiteralKeyword(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof WebLangParserListener ) ((WebLangParserListener)listener).exitLiteralKeyword(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof WebLangParserVisitor ) return ((WebLangParserVisitor<? extends T>)visitor).visitLiteralKeyword(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LiteralKeywordContext literalKeyword() throws RecognitionException {
		LiteralKeywordContext _localctx = new LiteralKeywordContext(_ctx, getState());
		enterRule(_localctx, 110, RULE_literalKeyword);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(493);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 3584L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001^\u01f0\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0002"+
		"#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007\'\u0002"+
		"(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007+\u0002,\u0007,\u0002"+
		"-\u0007-\u0002.\u0007.\u0002/\u0007/\u00020\u00070\u00021\u00071\u0002"+
		"2\u00072\u00023\u00073\u00024\u00074\u00025\u00075\u00026\u00076\u0002"+
		"7\u00077\u0001\u0000\u0005\u0000r\b\u0000\n\u0000\f\u0000u\t\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0003\u0001~\b\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0003\u0002\u0086\b\u0002\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0003\u0004\u0092\b\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0003\u0006\u00a2\b\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0005\u0007\u00aa\b\u0007\n\u0007\f\u0007"+
		"\u00ad\t\u0007\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\t"+
		"\u0001\n\u0001\n\u0001\n\u0001\n\u0005\n\u00ba\b\n\n\n\f\n\u00bd\t\n\u0001"+
		"\n\u0003\n\u00c0\b\n\u0003\n\u00c2\b\n\u0001\n\u0001\n\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0001\u000b\u0005\u000b\u00ca\b\u000b\n\u000b\f\u000b"+
		"\u00cd\t\u000b\u0001\u000b\u0003\u000b\u00d0\b\u000b\u0003\u000b\u00d2"+
		"\b\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\r\u0001\r\u0003\r\u00dc\b\r\u0001\u000e\u0001\u000e\u0001\u000e\u0003"+
		"\u000e\u00e1\b\u000e\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0003\u000f\u00e8\b\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0005"+
		"\u0010\u00ed\b\u0010\n\u0010\f\u0010\u00f0\t\u0010\u0001\u0010\u0003\u0010"+
		"\u00f3\b\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0003\u0011\u00fa\b\u0011\u0001\u0012\u0001\u0012\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0003\u0013\u0101\b\u0013\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0005\u0014\u0106\b\u0014\n\u0014\f\u0014\u0109\t\u0014\u0001\u0015\u0001"+
		"\u0015\u0001\u0015\u0005\u0015\u010e\b\u0015\n\u0015\f\u0015\u0111\t\u0015"+
		"\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016"+
		"\u0001\u0016\u0001\u0016\u0001\u0016\u0003\u0016\u011c\b\u0016\u0001\u0017"+
		"\u0001\u0017\u0001\u0018\u0001\u0018\u0001\u0018\u0005\u0018\u0123\b\u0018"+
		"\n\u0018\f\u0018\u0126\t\u0018\u0001\u0019\u0001\u0019\u0001\u001a\u0001"+
		"\u001a\u0003\u001a\u012c\b\u001a\u0001\u001b\u0001\u001b\u0005\u001b\u0130"+
		"\b\u001b\n\u001b\f\u001b\u0133\t\u001b\u0001\u001b\u0001\u001b\u0001\u001c"+
		"\u0001\u001c\u0001\u001c\u0005\u001c\u013a\b\u001c\n\u001c\f\u001c\u013d"+
		"\t\u001c\u0001\u001c\u0001\u001c\u0001\u001d\u0001\u001d\u0001\u001d\u0001"+
		"\u001d\u0001\u001e\u0001\u001e\u0001\u001e\u0005\u001e\u0148\b\u001e\n"+
		"\u001e\f\u001e\u014b\t\u001e\u0001\u001e\u0001\u001e\u0001\u001f\u0001"+
		"\u001f\u0001\u001f\u0001\u001f\u0001 \u0001 \u0001!\u0001!\u0001!\u0003"+
		"!\u0158\b!\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0003\"\u015f\b\"\u0001"+
		"#\u0004#\u0162\b#\u000b#\f#\u0163\u0001$\u0001$\u0001$\u0001$\u0001$\u0001"+
		"$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0003"+
		"$\u0175\b$\u0001%\u0001%\u0001&\u0001&\u0001\'\u0001\'\u0003\'\u017d\b"+
		"\'\u0001(\u0001(\u0001(\u0001(\u0001)\u0001)\u0001)\u0001)\u0001)\u0001"+
		")\u0001)\u0005)\u018a\b)\n)\f)\u018d\t)\u0001)\u0001)\u0001*\u0001*\u0001"+
		"*\u0001*\u0001*\u0005*\u0196\b*\n*\f*\u0199\t*\u0001*\u0003*\u019c\b*"+
		"\u0001*\u0001*\u0001+\u0001+\u0001+\u0001+\u0005+\u01a4\b+\n+\f+\u01a7"+
		"\t+\u0001,\u0001,\u0001,\u0001,\u0001-\u0001-\u0001-\u0001-\u0001.\u0001"+
		".\u0001.\u0005.\u01b4\b.\n.\f.\u01b7\t.\u0001.\u0001.\u0005.\u01bb\b."+
		"\n.\f.\u01be\t.\u0001.\u0001.\u0001.\u0001.\u0001/\u0001/\u0001/\u0005"+
		"/\u01c7\b/\n/\f/\u01ca\t/\u0001/\u0001/\u00010\u00010\u00010\u00010\u0003"+
		"0\u01d2\b0\u00011\u00011\u00011\u00011\u00011\u00012\u00012\u00013\u0004"+
		"3\u01dc\b3\u000b3\f3\u01dd\u00014\u00014\u00014\u00034\u01e3\b4\u0001"+
		"4\u00014\u00014\u00034\u01e8\b4\u00015\u00015\u00016\u00016\u00017\u0001"+
		"7\u00017\u0000\u00008\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012"+
		"\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,.02468:<>@BDFHJLNPRTVXZ\\"+
		"^`bdfhjln\u0000\f\u0002\u0000\u0019\u001aEH\u0001\u0000UV\u0001\u0000"+
		"WX\u0002\u0000\t\u000bYZ\u0004\u0000\u0004\u0004./57[[\u0002\u0000.7["+
		"[\u0003\u0000\u001b-88[[\u0001\u0000\u001b7\u0002\u00009>[[\u0001\u0000"+
		"?B\u0001\u00008A\u0001\u0000\t\u000b\u0203\u0000s\u0001\u0000\u0000\u0000"+
		"\u0002}\u0001\u0000\u0000\u0000\u0004\u0085\u0001\u0000\u0000\u0000\u0006"+
		"\u0087\u0001\u0000\u0000\u0000\b\u008c\u0001\u0000\u0000\u0000\n\u0095"+
		"\u0001\u0000\u0000\u0000\f\u009d\u0001\u0000\u0000\u0000\u000e\u00a6\u0001"+
		"\u0000\u0000\u0000\u0010\u00ae\u0001\u0000\u0000\u0000\u0012\u00b1\u0001"+
		"\u0000\u0000\u0000\u0014\u00b5\u0001\u0000\u0000\u0000\u0016\u00c5\u0001"+
		"\u0000\u0000\u0000\u0018\u00d5\u0001\u0000\u0000\u0000\u001a\u00db\u0001"+
		"\u0000\u0000\u0000\u001c\u00dd\u0001\u0000\u0000\u0000\u001e\u00e7\u0001"+
		"\u0000\u0000\u0000 \u00e9\u0001\u0000\u0000\u0000\"\u00f9\u0001\u0000"+
		"\u0000\u0000$\u00fb\u0001\u0000\u0000\u0000&\u00fd\u0001\u0000\u0000\u0000"+
		"(\u0102\u0001\u0000\u0000\u0000*\u010a\u0001\u0000\u0000\u0000,\u011b"+
		"\u0001\u0000\u0000\u0000.\u011d\u0001\u0000\u0000\u00000\u011f\u0001\u0000"+
		"\u0000\u00002\u0127\u0001\u0000\u0000\u00004\u012b\u0001\u0000\u0000\u0000"+
		"6\u012d\u0001\u0000\u0000\u00008\u0136\u0001\u0000\u0000\u0000:\u0140"+
		"\u0001\u0000\u0000\u0000<\u0144\u0001\u0000\u0000\u0000>\u014e\u0001\u0000"+
		"\u0000\u0000@\u0152\u0001\u0000\u0000\u0000B\u0157\u0001\u0000\u0000\u0000"+
		"D\u015e\u0001\u0000\u0000\u0000F\u0161\u0001\u0000\u0000\u0000H\u0174"+
		"\u0001\u0000\u0000\u0000J\u0176\u0001\u0000\u0000\u0000L\u0178\u0001\u0000"+
		"\u0000\u0000N\u017c\u0001\u0000\u0000\u0000P\u017e\u0001\u0000\u0000\u0000"+
		"R\u0182\u0001\u0000\u0000\u0000T\u0190\u0001\u0000\u0000\u0000V\u019f"+
		"\u0001\u0000\u0000\u0000X\u01a8\u0001\u0000\u0000\u0000Z\u01ac\u0001\u0000"+
		"\u0000\u0000\\\u01b0\u0001\u0000\u0000\u0000^\u01c3\u0001\u0000\u0000"+
		"\u0000`\u01d1\u0001\u0000\u0000\u0000b\u01d3\u0001\u0000\u0000\u0000d"+
		"\u01d8\u0001\u0000\u0000\u0000f\u01db\u0001\u0000\u0000\u0000h\u01e7\u0001"+
		"\u0000\u0000\u0000j\u01e9\u0001\u0000\u0000\u0000l\u01eb\u0001\u0000\u0000"+
		"\u0000n\u01ed\u0001\u0000\u0000\u0000pr\u0003\u0002\u0001\u0000qp\u0001"+
		"\u0000\u0000\u0000ru\u0001\u0000\u0000\u0000sq\u0001\u0000\u0000\u0000"+
		"st\u0001\u0000\u0000\u0000tv\u0001\u0000\u0000\u0000us\u0001\u0000\u0000"+
		"\u0000vw\u0005\u0000\u0000\u0001w\u0001\u0001\u0000\u0000\u0000x~\u0003"+
		"\u0004\u0002\u0000y~\u0003\\.\u0000z~\u00034\u001a\u0000{~\u0003N\'\u0000"+
		"|~\u0003P(\u0000}x\u0001\u0000\u0000\u0000}y\u0001\u0000\u0000\u0000}"+
		"z\u0001\u0000\u0000\u0000}{\u0001\u0000\u0000\u0000}|\u0001\u0000\u0000"+
		"\u0000~\u0003\u0001\u0000\u0000\u0000\u007f\u0086\u0003\u0006\u0003\u0000"+
		"\u0080\u0086\u0003\b\u0004\u0000\u0081\u0086\u0003\n\u0005\u0000\u0082"+
		"\u0086\u0003\f\u0006\u0000\u0083\u0086\u0003\u0010\b\u0000\u0084\u0086"+
		"\u0003\u0012\t\u0000\u0085\u007f\u0001\u0000\u0000\u0000\u0085\u0080\u0001"+
		"\u0000\u0000\u0000\u0085\u0081\u0001\u0000\u0000\u0000\u0085\u0082\u0001"+
		"\u0000\u0000\u0000\u0085\u0083\u0001\u0000\u0000\u0000\u0085\u0084\u0001"+
		"\u0000\u0000\u0000\u0086\u0005\u0001\u0000\u0000\u0000\u0087\u0088\u0005"+
		"\u0001\u0000\u0000\u0088\u0089\u0005[\u0000\u0000\u0089\u008a\u0005\u0002"+
		"\u0000\u0000\u008a\u008b\u0005\u0003\u0000\u0000\u008b\u0007\u0001\u0000"+
		"\u0000\u0000\u008c\u008d\u0005\u0004\u0000\u0000\u008d\u008e\u0005T\u0000"+
		"\u0000\u008e\u008f\u0005\u0003\u0000\u0000\u008f\u0091\u0005J\u0000\u0000"+
		"\u0090\u0092\u0003$\u0012\u0000\u0091\u0090\u0001\u0000\u0000\u0000\u0091"+
		"\u0092\u0001\u0000\u0000\u0000\u0092\u0093\u0001\u0000\u0000\u0000\u0093"+
		"\u0094\u0005K\u0000\u0000\u0094\t\u0001\u0000\u0000\u0000\u0095\u0096"+
		"\u0005I\u0000\u0000\u0096\u0097\u0005\u0004\u0000\u0000\u0097\u0098\u0005"+
		"S\u0000\u0000\u0098\u0099\u0005\u0005\u0000\u0000\u0099\u009a\u0005J\u0000"+
		"\u0000\u009a\u009b\u0005Y\u0000\u0000\u009b\u009c\u0005K\u0000\u0000\u009c"+
		"\u000b\u0001\u0000\u0000\u0000\u009d\u009e\u0005\u0006\u0000\u0000\u009e"+
		"\u009f\u0005[\u0000\u0000\u009f\u00a1\u0005J\u0000\u0000\u00a0\u00a2\u0003"+
		"\u000e\u0007\u0000\u00a1\u00a0\u0001\u0000\u0000\u0000\u00a1\u00a2\u0001"+
		"\u0000\u0000\u0000\u00a2\u00a3\u0001\u0000\u0000\u0000\u00a3\u00a4\u0005"+
		"K\u0000\u0000\u00a4\u00a5\u0005Q\u0000\u0000\u00a5\r\u0001\u0000\u0000"+
		"\u0000\u00a6\u00ab\u0005[\u0000\u0000\u00a7\u00a8\u0005P\u0000\u0000\u00a8"+
		"\u00aa\u0005[\u0000\u0000\u00a9\u00a7\u0001\u0000\u0000\u0000\u00aa\u00ad"+
		"\u0001\u0000\u0000\u0000\u00ab\u00a9\u0001\u0000\u0000\u0000\u00ab\u00ac"+
		"\u0001\u0000\u0000\u0000\u00ac\u000f\u0001\u0000\u0000\u0000\u00ad\u00ab"+
		"\u0001\u0000\u0000\u0000\u00ae\u00af\u0005\u0007\u0000\u0000\u00af\u00b0"+
		"\u0003$\u0012\u0000\u00b0\u0011\u0001\u0000\u0000\u0000\u00b1\u00b2\u0003"+
		"2\u0019\u0000\u00b2\u00b3\u0005T\u0000\u0000\u00b3\u00b4\u0003$\u0012"+
		"\u0000\u00b4\u0013\u0001\u0000\u0000\u0000\u00b5\u00c1\u0005L\u0000\u0000"+
		"\u00b6\u00bb\u0003$\u0012\u0000\u00b7\u00b8\u0005P\u0000\u0000\u00b8\u00ba"+
		"\u0003$\u0012\u0000\u00b9\u00b7\u0001\u0000\u0000\u0000\u00ba\u00bd\u0001"+
		"\u0000\u0000\u0000\u00bb\u00b9\u0001\u0000\u0000\u0000\u00bb\u00bc\u0001"+
		"\u0000\u0000\u0000\u00bc\u00bf\u0001\u0000\u0000\u0000\u00bd\u00bb\u0001"+
		"\u0000\u0000\u0000\u00be\u00c0\u0005P\u0000\u0000\u00bf\u00be\u0001\u0000"+
		"\u0000\u0000\u00bf\u00c0\u0001\u0000\u0000\u0000\u00c0\u00c2\u0001\u0000"+
		"\u0000\u0000\u00c1\u00b6\u0001\u0000\u0000\u0000\u00c1\u00c2\u0001\u0000"+
		"\u0000\u0000\u00c2\u00c3\u0001\u0000\u0000\u0000\u00c3\u00c4\u0005M\u0000"+
		"\u0000\u00c4\u0015\u0001\u0000\u0000\u0000\u00c5\u00d1\u0005N\u0000\u0000"+
		"\u00c6\u00cb\u0003\u0018\f\u0000\u00c7\u00c8\u0005P\u0000\u0000\u00c8"+
		"\u00ca\u0003\u0018\f\u0000\u00c9\u00c7\u0001\u0000\u0000\u0000\u00ca\u00cd"+
		"\u0001\u0000\u0000\u0000\u00cb\u00c9\u0001\u0000\u0000\u0000\u00cb\u00cc"+
		"\u0001\u0000\u0000\u0000\u00cc\u00cf\u0001\u0000\u0000\u0000\u00cd\u00cb"+
		"\u0001\u0000\u0000\u0000\u00ce\u00d0\u0005P\u0000\u0000\u00cf\u00ce\u0001"+
		"\u0000\u0000\u0000\u00cf\u00d0\u0001\u0000\u0000\u0000\u00d0\u00d2\u0001"+
		"\u0000\u0000\u0000\u00d1\u00c6\u0001\u0000\u0000\u0000\u00d1\u00d2\u0001"+
		"\u0000\u0000\u0000\u00d2\u00d3\u0001\u0000\u0000\u0000\u00d3\u00d4\u0005"+
		"O\u0000\u0000\u00d4\u0017\u0001\u0000\u0000\u0000\u00d5\u00d6\u0003\u001a"+
		"\r\u0000\u00d6\u00d7\u0005Q\u0000\u0000\u00d7\u00d8\u0003$\u0012\u0000"+
		"\u00d8\u0019\u0001\u0000\u0000\u0000\u00d9\u00dc\u0005Y\u0000\u0000\u00da"+
		"\u00dc\u00032\u0019\u0000\u00db\u00d9\u0001\u0000\u0000\u0000\u00db\u00da"+
		"\u0001\u0000\u0000\u0000\u00dc\u001b\u0001\u0000\u0000\u0000\u00dd\u00de"+
		"\u0003\u001e\u000f\u0000\u00de\u00e0\u0005J\u0000\u0000\u00df\u00e1\u0003"+
		" \u0010\u0000\u00e0\u00df\u0001\u0000\u0000\u0000\u00e0\u00e1\u0001\u0000"+
		"\u0000\u0000\u00e1\u00e2\u0001\u0000\u0000\u0000\u00e2\u00e3\u0005K\u0000"+
		"\u0000\u00e3\u001d\u0001\u0000\u0000\u0000\u00e4\u00e8\u0005\b\u0000\u0000"+
		"\u00e5\u00e8\u0005\u0003\u0000\u0000\u00e6\u00e8\u00030\u0018\u0000\u00e7"+
		"\u00e4\u0001\u0000\u0000\u0000\u00e7\u00e5\u0001\u0000\u0000\u0000\u00e7"+
		"\u00e6\u0001\u0000\u0000\u0000\u00e8\u001f\u0001\u0000\u0000\u0000\u00e9"+
		"\u00ee\u0003\"\u0011\u0000\u00ea\u00eb\u0005P\u0000\u0000\u00eb\u00ed"+
		"\u0003\"\u0011\u0000\u00ec\u00ea\u0001\u0000\u0000\u0000\u00ed\u00f0\u0001"+
		"\u0000\u0000\u0000\u00ee\u00ec\u0001\u0000\u0000\u0000\u00ee\u00ef\u0001"+
		"\u0000\u0000\u0000\u00ef\u00f2\u0001\u0000\u0000\u0000\u00f0\u00ee\u0001"+
		"\u0000\u0000\u0000\u00f1\u00f3\u0005P\u0000\u0000\u00f2\u00f1\u0001\u0000"+
		"\u0000\u0000\u00f2\u00f3\u0001\u0000\u0000\u0000\u00f3!\u0001\u0000\u0000"+
		"\u0000\u00f4\u00f5\u00032\u0019\u0000\u00f5\u00f6\u0005T\u0000\u0000\u00f6"+
		"\u00f7\u0003$\u0012\u0000\u00f7\u00fa\u0001\u0000\u0000\u0000\u00f8\u00fa"+
		"\u0003$\u0012\u0000\u00f9\u00f4\u0001\u0000\u0000\u0000\u00f9\u00f8\u0001"+
		"\u0000\u0000\u0000\u00fa#\u0001\u0000\u0000\u0000\u00fb\u00fc\u0003&\u0013"+
		"\u0000\u00fc%\u0001\u0000\u0000\u0000\u00fd\u0100\u0003(\u0014\u0000\u00fe"+
		"\u00ff\u0007\u0000\u0000\u0000\u00ff\u0101\u0003(\u0014\u0000\u0100\u00fe"+
		"\u0001\u0000\u0000\u0000\u0100\u0101\u0001\u0000\u0000\u0000\u0101\'\u0001"+
		"\u0000\u0000\u0000\u0102\u0107\u0003*\u0015\u0000\u0103\u0104\u0007\u0001"+
		"\u0000\u0000\u0104\u0106\u0003*\u0015\u0000\u0105\u0103\u0001\u0000\u0000"+
		"\u0000\u0106\u0109\u0001\u0000\u0000\u0000\u0107\u0105\u0001\u0000\u0000"+
		"\u0000\u0107\u0108\u0001\u0000\u0000\u0000\u0108)\u0001\u0000\u0000\u0000"+
		"\u0109\u0107\u0001\u0000\u0000\u0000\u010a\u010f\u0003,\u0016\u0000\u010b"+
		"\u010c\u0007\u0002\u0000\u0000\u010c\u010e\u0003,\u0016\u0000\u010d\u010b"+
		"\u0001\u0000\u0000\u0000\u010e\u0111\u0001\u0000\u0000\u0000\u010f\u010d"+
		"\u0001\u0000\u0000\u0000\u010f\u0110\u0001\u0000\u0000\u0000\u0110+\u0001"+
		"\u0000\u0000\u0000\u0111\u010f\u0001\u0000\u0000\u0000\u0112\u011c\u0003"+
		".\u0017\u0000\u0113\u011c\u0003\u0014\n\u0000\u0114\u011c\u0003\u0016"+
		"\u000b\u0000\u0115\u011c\u0003\u001c\u000e\u0000\u0116\u011c\u00030\u0018"+
		"\u0000\u0117\u0118\u0005J\u0000\u0000\u0118\u0119\u0003$\u0012\u0000\u0119"+
		"\u011a\u0005K\u0000\u0000\u011a\u011c\u0001\u0000\u0000\u0000\u011b\u0112"+
		"\u0001\u0000\u0000\u0000\u011b\u0113\u0001\u0000\u0000\u0000\u011b\u0114"+
		"\u0001\u0000\u0000\u0000\u011b\u0115\u0001\u0000\u0000\u0000\u011b\u0116"+
		"\u0001\u0000\u0000\u0000\u011b\u0117\u0001\u0000\u0000\u0000\u011c-\u0001"+
		"\u0000\u0000\u0000\u011d\u011e\u0007\u0003\u0000\u0000\u011e/\u0001\u0000"+
		"\u0000\u0000\u011f\u0124\u00032\u0019\u0000\u0120\u0121\u0005S\u0000\u0000"+
		"\u0121\u0123\u00032\u0019\u0000\u0122\u0120\u0001\u0000\u0000\u0000\u0123"+
		"\u0126\u0001\u0000\u0000\u0000\u0124\u0122\u0001\u0000\u0000\u0000\u0124"+
		"\u0125\u0001\u0000\u0000\u0000\u01251\u0001\u0000\u0000\u0000\u0126\u0124"+
		"\u0001\u0000\u0000\u0000\u0127\u0128\u0007\u0004\u0000\u0000\u01283\u0001"+
		"\u0000\u0000\u0000\u0129\u012c\u00036\u001b\u0000\u012a\u012c\u0003<\u001e"+
		"\u0000\u012b\u0129\u0001\u0000\u0000\u0000\u012b\u012a\u0001\u0000\u0000"+
		"\u0000\u012c5\u0001\u0000\u0000\u0000\u012d\u0131\u00038\u001c\u0000\u012e"+
		"\u0130\u0003D\"\u0000\u012f\u012e\u0001\u0000\u0000\u0000\u0130\u0133"+
		"\u0001\u0000\u0000\u0000\u0131\u012f\u0001\u0000\u0000\u0000\u0131\u0132"+
		"\u0001\u0000\u0000\u0000\u0132\u0134\u0001\u0000\u0000\u0000\u0133\u0131"+
		"\u0001\u0000\u0000\u0000\u0134\u0135\u0003:\u001d\u0000\u01357\u0001\u0000"+
		"\u0000\u0000\u0136\u0137\u0005\u0019\u0000\u0000\u0137\u013b\u0003J%\u0000"+
		"\u0138\u013a\u0003>\u001f\u0000\u0139\u0138\u0001\u0000\u0000\u0000\u013a"+
		"\u013d\u0001\u0000\u0000\u0000\u013b\u0139\u0001\u0000\u0000\u0000\u013b"+
		"\u013c\u0001\u0000\u0000\u0000\u013c\u013e\u0001\u0000\u0000\u0000\u013d"+
		"\u013b\u0001\u0000\u0000\u0000\u013e\u013f\u0005\u001a\u0000\u0000\u013f"+
		"9\u0001\u0000\u0000\u0000\u0140\u0141\u0005\u0017\u0000\u0000\u0141\u0142"+
		"\u0003J%\u0000\u0142\u0143\u0005\u001a\u0000\u0000\u0143;\u0001\u0000"+
		"\u0000\u0000\u0144\u0145\u0005\u0019\u0000\u0000\u0145\u0149\u0003J%\u0000"+
		"\u0146\u0148\u0003>\u001f\u0000\u0147\u0146\u0001\u0000\u0000\u0000\u0148"+
		"\u014b\u0001\u0000\u0000\u0000\u0149\u0147\u0001\u0000\u0000\u0000\u0149"+
		"\u014a\u0001\u0000\u0000\u0000\u014a\u014c\u0001\u0000\u0000\u0000\u014b"+
		"\u0149\u0001\u0000\u0000\u0000\u014c\u014d\u0005\u0018\u0000\u0000\u014d"+
		"=\u0001\u0000\u0000\u0000\u014e\u014f\u0003@ \u0000\u014f\u0150\u0005"+
		"T\u0000\u0000\u0150\u0151\u0003B!\u0000\u0151?\u0001\u0000\u0000\u0000"+
		"\u0152\u0153\u0007\u0005\u0000\u0000\u0153A\u0001\u0000\u0000\u0000\u0154"+
		"\u0158\u0005Y\u0000\u0000\u0155\u0158\u0005Z\u0000\u0000\u0156\u0158\u0003"+
		"0\u0018\u0000\u0157\u0154\u0001\u0000\u0000\u0000\u0157\u0155\u0001\u0000"+
		"\u0000\u0000\u0157\u0156\u0001\u0000\u0000\u0000\u0158C\u0001\u0000\u0000"+
		"\u0000\u0159\u015f\u00034\u001a\u0000\u015a\u015f\u0003\\.\u0000\u015b"+
		"\u015f\u0003N\'\u0000\u015c\u015f\u0003P(\u0000\u015d\u015f\u0003F#\u0000"+
		"\u015e\u0159\u0001\u0000\u0000\u0000\u015e\u015a\u0001\u0000\u0000\u0000"+
		"\u015e\u015b\u0001\u0000\u0000\u0000\u015e\u015c\u0001\u0000\u0000\u0000"+
		"\u015e\u015d\u0001\u0000\u0000\u0000\u015fE\u0001\u0000\u0000\u0000\u0160"+
		"\u0162\u0003H$\u0000\u0161\u0160\u0001\u0000\u0000\u0000\u0162\u0163\u0001"+
		"\u0000\u0000\u0000\u0163\u0161\u0001\u0000\u0000\u0000\u0163\u0164\u0001"+
		"\u0000\u0000\u0000\u0164G\u0001\u0000\u0000\u0000\u0165\u0175\u0005[\u0000"+
		"\u0000\u0166\u0175\u0005Y\u0000\u0000\u0167\u0175\u0005Z\u0000\u0000\u0168"+
		"\u0175\u0003n7\u0000\u0169\u0175\u0003L&\u0000\u016a\u0175\u0003l6\u0000"+
		"\u016b\u0175\u0005P\u0000\u0000\u016c\u0175\u0005Q\u0000\u0000\u016d\u0175"+
		"\u0005R\u0000\u0000\u016e\u0175\u0005S\u0000\u0000\u016f\u0175\u0005T"+
		"\u0000\u0000\u0170\u0175\u0005U\u0000\u0000\u0171\u0175\u0005V\u0000\u0000"+
		"\u0172\u0175\u0005W\u0000\u0000\u0173\u0175\u0005X\u0000\u0000\u0174\u0165"+
		"\u0001\u0000\u0000\u0000\u0174\u0166\u0001\u0000\u0000\u0000\u0174\u0167"+
		"\u0001\u0000\u0000\u0000\u0174\u0168\u0001\u0000\u0000\u0000\u0174\u0169"+
		"\u0001\u0000\u0000\u0000\u0174\u016a\u0001\u0000\u0000\u0000\u0174\u016b"+
		"\u0001\u0000\u0000\u0000\u0174\u016c\u0001\u0000\u0000\u0000\u0174\u016d"+
		"\u0001\u0000\u0000\u0000\u0174\u016e\u0001\u0000\u0000\u0000\u0174\u016f"+
		"\u0001\u0000\u0000\u0000\u0174\u0170\u0001\u0000\u0000\u0000\u0174\u0171"+
		"\u0001\u0000\u0000\u0000\u0174\u0172\u0001\u0000\u0000\u0000\u0174\u0173"+
		"\u0001\u0000\u0000\u0000\u0175I\u0001\u0000\u0000\u0000\u0176\u0177\u0007"+
		"\u0006\u0000\u0000\u0177K\u0001\u0000\u0000\u0000\u0178\u0179\u0007\u0007"+
		"\u0000\u0000\u0179M\u0001\u0000\u0000\u0000\u017a\u017d\u0003R)\u0000"+
		"\u017b\u017d\u0003T*\u0000\u017c\u017a\u0001\u0000\u0000\u0000\u017c\u017b"+
		"\u0001\u0000\u0000\u0000\u017dO\u0001\u0000\u0000\u0000\u017e\u017f\u0005"+
		"\f\u0000\u0000\u017f\u0180\u0003$\u0012\u0000\u0180\u0181\u0005\r\u0000"+
		"\u0000\u0181Q\u0001\u0000\u0000\u0000\u0182\u0183\u0005\u000e\u0000\u0000"+
		"\u0183\u0184\u0005\u0010\u0000\u0000\u0184\u0185\u00032\u0019\u0000\u0185"+
		"\u0186\u0005\u0011\u0000\u0000\u0186\u0187\u0003$\u0012\u0000\u0187\u018b"+
		"\u0005\u000f\u0000\u0000\u0188\u018a\u0003D\"\u0000\u0189\u0188\u0001"+
		"\u0000\u0000\u0000\u018a\u018d\u0001\u0000\u0000\u0000\u018b\u0189\u0001"+
		"\u0000\u0000\u0000\u018b\u018c\u0001\u0000\u0000\u0000\u018c\u018e\u0001"+
		"\u0000\u0000\u0000\u018d\u018b\u0001\u0000\u0000\u0000\u018e\u018f\u0003"+
		"X,\u0000\u018fS\u0001\u0000\u0000\u0000\u0190\u0191\u0005\u000e\u0000"+
		"\u0000\u0191\u0192\u0005\u0013\u0000\u0000\u0192\u0193\u0003$\u0012\u0000"+
		"\u0193\u0197\u0005\u000f\u0000\u0000\u0194\u0196\u0003D\"\u0000\u0195"+
		"\u0194\u0001\u0000\u0000\u0000\u0196\u0199\u0001\u0000\u0000\u0000\u0197"+
		"\u0195\u0001\u0000\u0000\u0000\u0197\u0198\u0001\u0000\u0000\u0000\u0198"+
		"\u019b\u0001\u0000\u0000\u0000\u0199\u0197\u0001\u0000\u0000\u0000\u019a"+
		"\u019c\u0003V+\u0000\u019b\u019a\u0001\u0000\u0000\u0000\u019b\u019c\u0001"+
		"\u0000\u0000\u0000\u019c\u019d\u0001\u0000\u0000\u0000\u019d\u019e\u0003"+
		"Z-\u0000\u019eU\u0001\u0000\u0000\u0000\u019f\u01a0\u0005\u000e\u0000"+
		"\u0000\u01a0\u01a1\u0005\u0014\u0000\u0000\u01a1\u01a5\u0005\u000f\u0000"+
		"\u0000\u01a2\u01a4\u0003D\"\u0000\u01a3\u01a2\u0001\u0000\u0000\u0000"+
		"\u01a4\u01a7\u0001\u0000\u0000\u0000\u01a5\u01a3\u0001\u0000\u0000\u0000"+
		"\u01a5\u01a6\u0001\u0000\u0000\u0000\u01a6W\u0001\u0000\u0000\u0000\u01a7"+
		"\u01a5\u0001\u0000\u0000\u0000\u01a8\u01a9\u0005\u000e\u0000\u0000\u01a9"+
		"\u01aa\u0005\u0012\u0000\u0000\u01aa\u01ab\u0005\u000f\u0000\u0000\u01ab"+
		"Y\u0001\u0000\u0000\u0000\u01ac\u01ad\u0005\u000e\u0000\u0000\u01ad\u01ae"+
		"\u0005\u0015\u0000\u0000\u01ae\u01af\u0005\u000f\u0000\u0000\u01af[\u0001"+
		"\u0000\u0000\u0000\u01b0\u01b1\u0005\u0019\u0000\u0000\u01b1\u01b5\u0005"+
		"8\u0000\u0000\u01b2\u01b4\u0003>\u001f\u0000\u01b3\u01b2\u0001\u0000\u0000"+
		"\u0000\u01b4\u01b7\u0001\u0000\u0000\u0000\u01b5\u01b3\u0001\u0000\u0000"+
		"\u0000\u01b5\u01b6\u0001\u0000\u0000\u0000\u01b6\u01b8\u0001\u0000\u0000"+
		"\u0000\u01b7\u01b5\u0001\u0000\u0000\u0000\u01b8\u01bc\u0005\u001a\u0000"+
		"\u0000\u01b9\u01bb\u0003^/\u0000\u01ba\u01b9\u0001\u0000\u0000\u0000\u01bb"+
		"\u01be\u0001\u0000\u0000\u0000\u01bc\u01ba\u0001\u0000\u0000\u0000\u01bc"+
		"\u01bd\u0001\u0000\u0000\u0000\u01bd\u01bf\u0001\u0000\u0000\u0000\u01be"+
		"\u01bc\u0001\u0000\u0000\u0000\u01bf\u01c0\u0005\u0017\u0000\u0000\u01c0"+
		"\u01c1\u00058\u0000\u0000\u01c1\u01c2\u0005\u001a\u0000\u0000\u01c2]\u0001"+
		"\u0000\u0000\u0000\u01c3\u01c4\u0003`0\u0000\u01c4\u01c8\u0005N\u0000"+
		"\u0000\u01c5\u01c7\u0003b1\u0000\u01c6\u01c5\u0001\u0000\u0000\u0000\u01c7"+
		"\u01ca\u0001\u0000\u0000\u0000\u01c8\u01c6\u0001\u0000\u0000\u0000\u01c8"+
		"\u01c9\u0001\u0000\u0000\u0000\u01c9\u01cb\u0001\u0000\u0000\u0000\u01ca"+
		"\u01c8\u0001\u0000\u0000\u0000\u01cb\u01cc\u0005O\u0000\u0000\u01cc_\u0001"+
		"\u0000\u0000\u0000\u01cd\u01d2\u0003J%\u0000\u01ce\u01cf\u0005S\u0000"+
		"\u0000\u01cf\u01d2\u0005[\u0000\u0000\u01d0\u01d2\u0005D\u0000\u0000\u01d1"+
		"\u01cd\u0001\u0000\u0000\u0000\u01d1\u01ce\u0001\u0000\u0000\u0000\u01d1"+
		"\u01d0\u0001\u0000\u0000\u0000\u01d2a\u0001\u0000\u0000\u0000\u01d3\u01d4"+
		"\u0003d2\u0000\u01d4\u01d5\u0005Q\u0000\u0000\u01d5\u01d6\u0003f3\u0000"+
		"\u01d6\u01d7\u0005R\u0000\u0000\u01d7c\u0001\u0000\u0000\u0000\u01d8\u01d9"+
		"\u0007\b\u0000\u0000\u01d9e\u0001\u0000\u0000\u0000\u01da\u01dc\u0003"+
		"h4\u0000\u01db\u01da\u0001\u0000\u0000\u0000\u01dc\u01dd\u0001\u0000\u0000"+
		"\u0000\u01dd\u01db\u0001\u0000\u0000\u0000\u01dd\u01de\u0001\u0000\u0000"+
		"\u0000\u01deg\u0001\u0000\u0000\u0000\u01df\u01e8\u0005Y\u0000\u0000\u01e0"+
		"\u01e2\u0005Z\u0000\u0000\u01e1\u01e3\u0003j5\u0000\u01e2\u01e1\u0001"+
		"\u0000\u0000\u0000\u01e2\u01e3\u0001\u0000\u0000\u0000\u01e3\u01e8\u0001"+
		"\u0000\u0000\u0000\u01e4\u01e8\u0005[\u0000\u0000\u01e5\u01e8\u0005C\u0000"+
		"\u0000\u01e6\u01e8\u0003l6\u0000\u01e7\u01df\u0001\u0000\u0000\u0000\u01e7"+
		"\u01e0\u0001\u0000\u0000\u0000\u01e7\u01e4\u0001\u0000\u0000\u0000\u01e7"+
		"\u01e5\u0001\u0000\u0000\u0000\u01e7\u01e6\u0001\u0000\u0000\u0000\u01e8"+
		"i\u0001\u0000\u0000\u0000\u01e9\u01ea\u0007\t\u0000\u0000\u01eak\u0001"+
		"\u0000\u0000\u0000\u01eb\u01ec\u0007\n\u0000\u0000\u01ecm\u0001\u0000"+
		"\u0000\u0000\u01ed\u01ee\u0007\u000b\u0000\u0000\u01eeo\u0001\u0000\u0000"+
		"\u0000+s}\u0085\u0091\u00a1\u00ab\u00bb\u00bf\u00c1\u00cb\u00cf\u00d1"+
		"\u00db\u00e0\u00e7\u00ee\u00f2\u00f9\u0100\u0107\u010f\u011b\u0124\u012b"+
		"\u0131\u013b\u0149\u0157\u015e\u0163\u0174\u017c\u018b\u0197\u019b\u01a5"+
		"\u01b5\u01bc\u01c8\u01d1\u01dd\u01e2\u01e7";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}
