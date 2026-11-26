grammar SimpleLang;

// Parser rules
program
    : translationUnit? EOF ;

translationUnit
    : externalDeclaration+ ;

externalDeclaration
    : functionDefinition 
    | declaration 
    | ';' ;

functionDefinition
    : declarationSpecifiers? declarator declarationList? compoundStatement ;

declarationList
    : declaration+ ;

declaration
    : declarationSpecifiers initDeclaratorList? ';' 
    | staticAssertDeclaration ;

declarationSpecifiers
    : declarationSpecifier+ ;

declarationSpecifier
    : storageClassSpecifier
    | typeSpecifier
    | typeQualifier
    | functionSpecifier
    | alignmentSpecifier ;

storageClassSpecifier
    : 'typedef' | 'extern' | 'static' | '_Thread_local' | 'auto' | 'register' ;

typeSpecifier
    : 'void' | 'char' | 'short' | 'int' | 'long' | 'float' | 'double' 
    | 'signed' | 'unsigned' | '_Bool' | '_Complex' | '_Imaginary'
    | atomicTypeSpecifier
    | structOrUnionSpecifier
    | enumSpecifier
    | typedefName ;

typeQualifier
    : 'const' | 'restrict' | 'volatile' | '_Atomic' ;

functionSpecifier
    : 'inline' | '_Noreturn' ;

alignmentSpecifier
    : '_Alignas' '(' typeName ')' 
    | '_Alignas' '(' constantExpression ')' ;

atomicTypeSpecifier
    : '_Atomic' '(' typeName ')' ;

structOrUnionSpecifier
    : structOrUnion Identifier? '{' structDeclarationList '}'
    | structOrUnion Identifier ;

structOrUnion
    : 'struct' | 'union' ;

structDeclarationList
    : structDeclaration+ ;

structDeclaration
    : specifierQualifierList structDeclaratorList? ';'
    | staticAssertDeclaration ;

specifierQualifierList
    : (typeSpecifier | typeQualifier)+ ;

structDeclaratorList
    : structDeclarator (',' structDeclarator)* ;

structDeclarator
    : declarator
    | declarator? ':' constantExpression ;

enumSpecifier
    : 'enum' Identifier? '{' enumeratorList ','? '}'
    | 'enum' Identifier ;

enumeratorList
    : enumerator (',' enumerator)* ;

enumerator
    : enumerationConstant ('=' constantExpression)? ;

enumerationConstant
    : Identifier ;

typedefName
    : Identifier ;

initDeclaratorList
    : initDeclarator (',' initDeclarator)* ;

initDeclarator
    : declarator ('=' initializer)? ;

declarator
    : pointer? directDeclarator ;

directDeclarator
    : Identifier
    | '(' declarator ')'
    | directDeclarator '[' typeQualifierList? assignmentExpression? ']'
    | directDeclarator '[' 'static' typeQualifierList? assignmentExpression ']'
    | directDeclarator '[' typeQualifierList 'static' assignmentExpression ']'
    | directDeclarator '[' typeQualifierList? '*' ']'
    | directDeclarator '(' parameterTypeList ')'
    | directDeclarator '(' identifierList? ')' ;

pointer
    : '*' typeQualifierList? pointer?
    | '*' typeQualifierList? ;

typeQualifierList
    : typeQualifier+ ;

parameterTypeList
    : parameterList (',' '...')? ;

parameterList
    : parameterDeclaration (',' parameterDeclaration)* ;

parameterDeclaration
    : declarationSpecifiers declarator
    | declarationSpecifiers abstractDeclarator? ;

identifierList
    : Identifier (',' Identifier)* ;

typeName
    : specifierQualifierList abstractDeclarator? ;

abstractDeclarator
    : pointer
    | pointer? directAbstractDeclarator ;

directAbstractDeclarator
    : '(' abstractDeclarator ')'
    | directAbstractDeclarator? '[' typeQualifierList? assignmentExpression? ']'
    | directAbstractDeclarator? '[' 'static' typeQualifierList? assignmentExpression ']'
    | directAbstractDeclarator? '[' typeQualifierList 'static' assignmentExpression ']'
    | directAbstractDeclarator? '[' '*' ']'
    | directAbstractDeclarator? '(' parameterTypeList? ')'
    | directAbstractDeclarator? '(' identifierList? ')' ;

initializer
    : assignmentExpression
    | '{' initializerList ','? '}' ;

initializerList
    : designation? initializer (',' designation? initializer)* ;

designation
    : designatorList '=' ;

designatorList
    : designator+ ;

designator
    : '[' constantExpression ']'
    | '.' Identifier ;

staticAssertDeclaration
    : '_Static_assert' '(' constantExpression ',' StringLiteral ')' ';' ;

statement
    : labeledStatement
    | compoundStatement
    | expressionStatement
    | selectionStatement
    | iterationStatement
    | jumpStatement ;

labeledStatement
    : Identifier ':' statement
    | 'case' constantExpression ':' statement
    | 'default' ':' statement ;

compoundStatement
    : '{' blockItemList? '}' ;

blockItemList
    : blockItem+ ;

blockItem
    : declaration
    | statement ;

expressionStatement
    : expression? ';' ;

selectionStatement
    : 'if' '(' expression ')' statement ('else' statement)?
    | 'switch' '(' expression ')' statement ;

iterationStatement
    : 'while' '(' expression ')' statement
    | 'do' statement 'while' '(' expression ')' ';'
    | 'for' '(' expression? ';' expression? ';' expression? ')' statement
    | 'for' '(' declaration expression? ';' expression? ')' statement ;

jumpStatement
    : 'goto' Identifier ';'
    | 'continue' ';'
    | 'break' ';'
    | 'return' expression? ';' ;

expression
    : assignmentExpression (',' assignmentExpression)* ;

assignmentExpression
    : conditionalExpression
    | unaryExpression assignmentOperator assignmentExpression ;

assignmentOperator
    : '=' | '*=' | '/=' | '%=' | '+=' | '-=' | '<<=' | '>>=' | '&=' | '^=' | '|=' ;

conditionalExpression
    : logicalOrExpression ('?' expression ':' conditionalExpression)? ;

constantExpression
    : conditionalExpression ;

logicalOrExpression
    : logicalAndExpression ('||' logicalAndExpression)* ;

logicalAndExpression
    : inclusiveOrExpression ('&&' inclusiveOrExpression)* ;

inclusiveOrExpression
    : exclusiveOrExpression ('|' exclusiveOrExpression)* ;

exclusiveOrExpression
    : andExpression ('^' andExpression)* ;

andExpression
    : equalityExpression ('&' equalityExpression)* ;

equalityExpression
    : relationalExpression (('==' | '!=') relationalExpression)* ;

relationalExpression
    : shiftExpression (('<' | '>' | '<=' | '>=') shiftExpression)* ;

shiftExpression
    : additiveExpression (('<<' | '>>') additiveExpression)* ;

additiveExpression
    : multiplicativeExpression (('+' | '-') multiplicativeExpression)* ;

multiplicativeExpression
    : castExpression (('*' | '/' | '%') castExpression)* ;

castExpression
    : '(' typeName ')' castExpression
    | unaryExpression ;

unaryExpression
    : postfixExpression
    | '++' unaryExpression
    | '--' unaryExpression
    | unaryOperator castExpression
    | 'sizeof' unaryExpression
    | 'sizeof' '(' typeName ')'
    | '_Alignof' '(' typeName ')' ;

unaryOperator
    : '&' | '*' | '+' | '-' | '~' | '!' ;

postfixExpression
    : primaryExpression
    | postfixExpression '[' expression ']'
    | postfixExpression '(' argumentExpressionList? ')'
    | postfixExpression '.' Identifier
    | postfixExpression '->' Identifier
    | postfixExpression '++'
    | postfixExpression '--'
    | '(' typeName ')' '{' initializerList ','? '}' ;

argumentExpressionList
    : assignmentExpression (',' assignmentExpression)* ;

primaryExpression
    : Identifier
    | Constant
    | StringLiteral+
    | '(' expression ')'
    | genericSelection ;

genericSelection
    : '_Generic' '(' assignmentExpression ',' genericAssocList ')' ;

genericAssocList
    : genericAssociation (',' genericAssociation)* ;

genericAssociation
    : typeName ':' assignmentExpression
    | 'default' ':' assignmentExpression ;

// Lexer rules
Auto : 'auto';
Break : 'break';
Case : 'case';
Char : 'char';
Const : 'const';
Continue : 'continue';
Default : 'default';
Do : 'do';
Double : 'double';
Else : 'else';
Enum : 'enum';
Extern : 'extern';
Float : 'float';
For : 'for';
Goto : 'goto';
If : 'if';
Inline : 'inline';
Int : 'int';
Long : 'long';
Register : 'register';
Restrict : 'restrict';
Return : 'return';
Short : 'short';
Signed : 'signed';
Sizeof : 'sizeof';
Static : 'static';
Struct : 'struct';
Switch : 'switch';
Typedef : 'typedef';
Union : 'union';
Unsigned : 'unsigned';
Void : 'void';
Volatile : 'volatile';
While : 'while';

Alignas : '_Alignas';
Alignof : '_Alignof';
Atomic : '_Atomic';
Bool : '_Bool';
Complex : '_Complex';
Generic : '_Generic';
Imaginary : '_Imaginary';
Noreturn : '_Noreturn';
StaticAssert : '_Static_assert';
ThreadLocal : '_Thread_local';

LeftParen : '(';
RightParen : ')';
LeftBracket : '[';
RightBracket : ']';
LeftBrace : '{';
RightBrace : '}';

Less : '<';
LessEqual : '<=';
Greater : '>';
GreaterEqual : '>=';
LeftShift : '<<';
RightShift : '>>';

Plus : '+';
PlusPlus : '++';
Minus : '-';
MinusMinus : '--';
Star : '*';
Div : '/';
Mod : '%';

And : '&';
Or : '|';
AndAnd : '&&';
OrOr : '||';
Caret : '^';
Not : '!';
Tilde : '~';

Question : '?';
Colon : ':';
Semi : ';';
Comma : ',';

Assign : '=';
StarAssign : '*=';
DivAssign : '/=';
ModAssign : '%=';
PlusAssign : '+=';
MinusAssign : '-=';
LeftShiftAssign : '<<=';
RightShiftAssign : '>>=';
AndAssign : '&=';
XorAssign : '^=';
OrAssign : '|=';

Equal : '==';
NotEqual : '!=';

Arrow : '->';
Dot : '.';
Ellipsis : '...';

Identifier
    : IdentifierNondigit (IdentifierNondigit | Digit)* ;

fragment IdentifierNondigit
    : Nondigit | UniversalCharacterName ;

fragment Nondigit
    : [a-zA-Z_] ;

fragment Digit
    : [0-9] ;

fragment UniversalCharacterName
    : '\\u' HexQuad | '\\U' HexQuad HexQuad ;

fragment HexQuad
    : HexadecimalDigit HexadecimalDigit HexadecimalDigit HexadecimalDigit ;

Constant
    : IntegerConstant
    | FloatingConstant
    | CharacterConstant ;

fragment IntegerConstant
    : DecimalConstant IntegerSuffix?
    | OctalConstant IntegerSuffix?
    | HexadecimalConstant IntegerSuffix?
    | BinaryConstant IntegerSuffix? ;

fragment BinaryConstant
    : '0' [bB] [0-1]+ ;

fragment DecimalConstant
    : NonzeroDigit Digit* ;

fragment OctalConstant
    : '0' OctalDigit* ;

fragment HexadecimalConstant
    : HexadecimalPrefix HexadecimalDigit+ ;

fragment HexadecimalPrefix
    : '0' [xX] ;

fragment NonzeroDigit
    : [1-9] ;

fragment OctalDigit
    : [0-7] ;

fragment HexadecimalDigit
    : [0-9a-fA-F] ;

fragment IntegerSuffix
    : UnsignedSuffix LongSuffix?
    | UnsignedSuffix LongLongSuffix
    | LongSuffix UnsignedSuffix?
    | LongLongSuffix UnsignedSuffix? ;

fragment UnsignedSuffix
    : [uU] ;

fragment LongSuffix
    : [lL] ;

fragment LongLongSuffix
    : 'll' | 'LL' ;

fragment FloatingConstant
    : DecimalFloatingConstant
    | HexadecimalFloatingConstant ;

fragment DecimalFloatingConstant
    : FractionalConstant ExponentPart? FloatingSuffix?
    | DigitSequence ExponentPart FloatingSuffix? ;

fragment HexadecimalFloatingConstant
    : HexadecimalPrefix (HexadecimalFractionalConstant | HexadecimalDigitSequence) 
      BinaryExponentPart FloatingSuffix? ;

fragment FractionalConstant
    : DigitSequence? '.' DigitSequence
    | DigitSequence '.' ;

fragment ExponentPart
    : [eE] Sign? DigitSequence ;

fragment Sign
    : [+-] ;

DigitSequence
    : Digit+ ;

fragment HexadecimalFractionalConstant
    : HexadecimalDigitSequence? '.' HexadecimalDigitSequence
    | HexadecimalDigitSequence '.' ;

fragment BinaryExponentPart
    : [pP] Sign? DigitSequence ;

fragment HexadecimalDigitSequence
    : HexadecimalDigit+ ;

fragment FloatingSuffix
    : [flFL] ;

fragment CharacterConstant
    : '\'' CCharSequence '\''
    | 'L\'' CCharSequence '\''
    | 'u\'' CCharSequence '\''
    | 'U\'' CCharSequence '\'' ;

fragment CCharSequence
    : CChar+ ;

fragment CChar
    : ~['\\\r\n] | EscapeSequence ;

fragment EscapeSequence
    : SimpleEscapeSequence
    | OctalEscapeSequence
    | HexadecimalEscapeSequence
    | UniversalCharacterName ;

fragment SimpleEscapeSequence
    : '\\' ['"?abfnrtv\\] ;

fragment OctalEscapeSequence
    : '\\' OctalDigit OctalDigit? OctalDigit? ;

fragment HexadecimalEscapeSequence
    : '\\x' HexadecimalDigit+ ;

StringLiteral
    : EncodingPrefix? '"' SCharSequence? '"' ;

fragment EncodingPrefix
    : 'u8' | 'u' | 'U' | 'L' ;

fragment SCharSequence
    : SChar+ ;

fragment SChar
    : ~["\\\r\n] | EscapeSequence | '\\\n' | '\\\r\n' ;

MultiLineMacro
    : '#' (~[\n]*? '\\' '\r'? '\n')+ ~ [\n]+ -> channel(HIDDEN) ;

Directive
    : '#' ~[\n]* -> channel(HIDDEN) ;

Whitespace
    : [ \t]+ -> skip ;

Newline
    : ('\r' '\n'? | '\n') -> skip ;

BlockComment
    : '/*' .*? '*/' -> skip ;

LineComment
    : '//' ~[\r\n]* -> skip ;
