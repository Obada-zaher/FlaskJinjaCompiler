parser grammar WebLangParser;

options { tokenVocab=WebLangLexer; }

// Program structure
program
    : statement* EOF
    ;

statement
    : pythonStatement
    | cssBlock
    | htmlElement
    | jinjaStatement
    | jinjaExpression
    ;

// Python/Flask rules
pythonStatement
    : importStatement
    | appAssignment
    | routeDecorator
    | functionDef
    | returnStatement
    | assignment
    ;

importStatement
    : FROM IDENTIFIER IMPORT FLASK
    ;

appAssignment
    : APP EQUALS FLASK LEFT_PAREN expression? RIGHT_PAREN
    ;

routeDecorator
    : AT APP DOT ROUTE LEFT_PAREN STRING RIGHT_PAREN
    ;

functionDef
    : DEF IDENTIFIER LEFT_PAREN parameterList? RIGHT_PAREN COLON
    ;

parameterList
    : IDENTIFIER (COMMA IDENTIFIER)*
    ;

returnStatement
    : RETURN expression
    ;

assignment
    : variableName EQUALS expression
    ;

listLiteral
    : LEFT_BRACKET (expression (COMMA expression)* COMMA?)? RIGHT_BRACKET
    ;

dictLiteral
    : LEFT_BRACE (keyValuePair (COMMA keyValuePair)* COMMA?)? RIGHT_BRACE
    ;

keyValuePair
    : dictKey COLON expression
    ;

dictKey
    : STRING
    | variableName
    ;

functionCall
    : callableName LEFT_PAREN argumentList? RIGHT_PAREN
    ;

callableName
    : RENDER_TEMPLATE
    | FLASK
    | variableAccess
    ;

argumentList
    : argument (COMMA argument)* COMMA?
    ;

argument
    : variableName EQUALS expression
    | expression
    ;

expression
    : comparisonExpression
    ;

comparisonExpression
    : additiveExpression ((EQUAL_EQUAL | NOT_EQUAL | LESS_EQUAL | GREATER_EQUAL | TAG_OPEN | TAG_CLOSE) additiveExpression)?
    ;

additiveExpression
    : multiplicativeExpression ((PLUS | MINUS) multiplicativeExpression)*
    ;

multiplicativeExpression
    : primaryExpression ((STAR | SLASH) primaryExpression)*
    ;

primaryExpression
    : literal
    | listLiteral
    | dictLiteral
    | functionCall
    | variableAccess
    | LEFT_PAREN expression RIGHT_PAREN
    ;

literal
    : STRING
    | NUMBER
    | TRUE
    | FALSE
    | NONE
    ;

variableAccess
    : variableName (DOT variableName)*
    ;

variableName
    : IDENTIFIER
    | APP
    | NAME
    | VALUE
    | TYPE
    | ID
    | CLASS
    ;

// HTML rules
htmlElement
    : normalHtmlElement
    | selfClosingTag
    ;

normalHtmlElement
    : openTag htmlContent* closeTag
    ;

openTag
    : TAG_OPEN tagName attribute* TAG_CLOSE
    ;

closeTag
    : TAG_CLOSE_OPEN tagName TAG_CLOSE
    ;

selfClosingTag
    : TAG_OPEN tagName attribute* TAG_SELF_CLOSE
    ;

attribute
    : attributeName EQUALS attributeValue
    ;

attributeName
    : CLASS
    | ID
    | HREF
    | SRC
    | ALT
    | METHOD
    | ACTION
    | TYPE
    | VALUE
    | NAME
    | IDENTIFIER
    ;

attributeValue
    : STRING
    | NUMBER
    | variableAccess
    ;

htmlContent
    : htmlElement
    | cssBlock
    | jinjaStatement
    | jinjaExpression
    | htmlText
    ;

htmlText
    : htmlTextAtom+
    ;

htmlTextAtom
    : IDENTIFIER
    | STRING
    | NUMBER
    | keywordTextAtom
    | literalKeyword
    | htmlKeyword
    | cssKeyword
    | COMMA
    | COLON
    | SEMICOLON
    | DOT
    | EQUALS
    | PLUS
    | MINUS
    | STAR
    | SLASH
    ;

keywordTextAtom
    : FROM
    | IMPORT
    | FLASK
    | APP
    | ROUTE
    | DEF
    | RETURN
    | RENDER_TEMPLATE
    | FOR
    | IN
    | IF
    | ELSE
    | TRUE
    | FALSE
    | NONE
    ;

tagName
    : HTML
    | HEAD
    | BODY
    | TITLE
    | DIV
    | H1
    | H2
    | P
    | UL
    | LI
    | A
    | IMG
    | FORM
    | INPUT
    | BUTTON
    | TABLE
    | TR
    | TD
    | TH
    | STYLE
    | IDENTIFIER
    ;

htmlKeyword
    : HTML
    | HEAD
    | BODY
    | TITLE
    | DIV
    | H1
    | H2
    | P
    | UL
    | LI
    | A
    | IMG
    | FORM
    | INPUT
    | BUTTON
    | TABLE
    | TR
    | TD
    | TH
    | CLASS
    | ID
    | HREF
    | SRC
    | ALT
    | METHOD
    | ACTION
    | TYPE
    | VALUE
    | NAME
    ;

// Jinja2 rules
// End markers are helper rules only and are not standalone statements.
jinjaStatement
    : jinjaFor
    | jinjaIf
    ;

jinjaExpression
    : JINJA_EXPR_OPEN expression JINJA_EXPR_CLOSE
    ;

jinjaFor
    : JINJA_STMT_OPEN FOR variableName IN expression JINJA_STMT_CLOSE htmlContent* jinjaEndFor
    ;

jinjaIf
    : JINJA_STMT_OPEN IF expression JINJA_STMT_CLOSE htmlContent* jinjaElse? jinjaEndIf
    ;

jinjaElse
    : JINJA_STMT_OPEN ELSE JINJA_STMT_CLOSE htmlContent*
    ;

jinjaEndFor
    : JINJA_STMT_OPEN ENDFOR JINJA_STMT_CLOSE
    ;

jinjaEndIf
    : JINJA_STMT_OPEN ENDIF JINJA_STMT_CLOSE
    ;

// CSS rules
cssBlock
    : TAG_OPEN STYLE attribute* TAG_CLOSE cssRule* TAG_CLOSE_OPEN STYLE TAG_CLOSE
    ;

cssRule
    : cssSelector LEFT_BRACE cssDeclaration* RIGHT_BRACE
    ;

cssSelector
    : tagName
    | DOT IDENTIFIER
    | CSS_ID_SELECTOR
    ;

cssDeclaration
    : cssProperty COLON cssValue SEMICOLON
    ;

cssProperty
    : COLOR
    | BACKGROUND
    | FONT_SIZE
    | MARGIN
    | PADDING
    | BORDER
    | IDENTIFIER
    ;

cssValue
    : cssValueAtom+
    ;

cssValueAtom
    : STRING
    | NUMBER cssUnit?
    | IDENTIFIER
    | HEX_COLOR
    | cssKeyword
    ;

cssUnit
    : PX
    | EM
    | REM
    | PERCENT
    ;

cssKeyword
    : STYLE
    | COLOR
    | BACKGROUND
    | FONT_SIZE
    | MARGIN
    | PADDING
    | BORDER
    | PX
    | EM
    | REM
    ;

literalKeyword
    : TRUE
    | FALSE
    | NONE
    ;
