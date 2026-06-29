lexer grammar WebLangLexer;

// Python/Flask keywords
FROM: 'from';
IMPORT: 'import';
FLASK: 'Flask';
APP: 'app';
ROUTE: 'route';
DEF: 'def';
RETURN: 'return';
RENDER_TEMPLATE: 'render_template';
TRUE: 'True' | 'true';
FALSE: 'False' | 'false';
NONE: 'None' | 'none';

// Jinja2 tokens
JINJA_EXPR_OPEN: '{{';
JINJA_EXPR_CLOSE: '}}';
JINJA_STMT_OPEN: '{%';
JINJA_STMT_CLOSE: '%}';
FOR: 'for';
IN: 'in';
ENDFOR: 'endfor';
IF: 'if';
ELSE: 'else';
ENDIF: 'endif';

// HTML tokens
HTML_COMMENT: '<!--' .*? '-->' -> skip;
TAG_CLOSE_OPEN: '</';
TAG_SELF_CLOSE: '/>';
TAG_OPEN: '<';
TAG_CLOSE: '>';

HTML: 'html';
HEAD: 'head';
BODY: 'body';
TITLE: 'title';
DIV: 'div';
H1: 'h1';
H2: 'h2';
P: 'p';
UL: 'ul';
LI: 'li';
A: 'a';
IMG: 'img';
FORM: 'form';
INPUT: 'input';
BUTTON: 'button';
TABLE: 'table';
TR: 'tr';
TD: 'td';
TH: 'th';

CLASS: 'class';
ID: 'id';
HREF: 'href';
SRC: 'src';
ALT: 'alt';
METHOD: 'method';
ACTION: 'action';
TYPE: 'type';
VALUE: 'value';
NAME: 'name';

// CSS tokens
STYLE: 'style';
COLOR: 'color';
BACKGROUND: 'background';
FONT_SIZE: 'font-size';
MARGIN: 'margin';
PADDING: 'padding';
BORDER: 'border';
PX: 'px';
EM: 'em';
REM: 'rem';
PERCENT: '%';
HEX_COLOR: '#' HEX_DIGIT HEX_DIGIT HEX_DIGIT (HEX_DIGIT HEX_DIGIT HEX_DIGIT)?;
CSS_ID_SELECTOR: '#' IDENTIFIER_START IDENTIFIER_PART*;

// Operators and punctuation
EQUAL_EQUAL: '==';
NOT_EQUAL: '!=';
LESS_EQUAL: '<=';
GREATER_EQUAL: '>=';
AT: '@';
LEFT_PAREN: '(';
RIGHT_PAREN: ')';
LEFT_BRACKET: '[';
RIGHT_BRACKET: ']';
LEFT_BRACE: '{';
RIGHT_BRACE: '}';
COMMA: ',';
COLON: ':';
SEMICOLON: ';';
DOT: '.';
EQUALS: '=';
PLUS: '+';
MINUS: '-';
STAR: '*';
SLASH: '/';

// Literals
STRING
    : '"' (ESCAPE_SEQUENCE | ~["\\\r\n])* '"'
    | '\'' (ESCAPE_SEQUENCE | ~['\\\r\n])* '\''
    ;

NUMBER: DIGIT+ ('.' DIGIT+)?;

// Identifiers
IDENTIFIER: IDENTIFIER_START IDENTIFIER_PART*;

// Skipped tokens
PYTHON_COMMENT: '#' [ \t]+ ~[\r\n]* -> skip;
CSS_COMMENT: '/*' .*? '*/' -> skip;
WS: [ \t\r\n]+ -> skip;

fragment IDENTIFIER_START: [a-zA-Z_];
fragment IDENTIFIER_PART: [a-zA-Z_0-9];
fragment DIGIT: [0-9];
fragment HEX_DIGIT: [0-9a-fA-F];
fragment ESCAPE_SEQUENCE: '\\' .;
