grammar IoTScript;

/* ----------------- PARSER RULES ----------------- */
program      : statement+ ;

statement    : definition
             | connection
             | dev_decl
             | assignment
             | event_loop
             | if_stmt
             | system_call
             | ';' ; // Permitir puntos y coma vacíos

definition   : 'define' ID '=' (NUMBER | STRING) ';' ;

connection   : 'connect' STRING 'via' ID ';' ;

dev_decl     : 'device' ID 'as' type ';' ;

type         : 'bool' | 'int' | 'float' | 'string' | 'percent' ;

assignment   : 'set' ID 'to' value ';' ;

value : BOOL_VAL | NUMBER | ID ;

read_op      : 'read' ID ';' ;

event_loop   : 'every' NUMBER TIME_UNIT 'do' '{' (statement | read_op)* '}' ;

if_stmt      : 'if' condition 'then' '{' statement+ '}' ('else' '{' statement+ '}')? ;

condition : (ID | NUMBER | BOOL_VAL) OP (ID | NUMBER | BOOL_VAL) ;

system_call  : 'system' '.' ID '(' (STRING | ID) ')' ';' ;

// --- LEXER RULES ---

// Palabras Reservadas (Tokens de coincidencia exacta)
SET      : 'set' ;
TO       : 'to' ;
READ     : 'read' ;
EVERY    : 'every' ;
DO       : 'do' ;
IF       : 'if' ;
THEN     : 'then' ;
ELSE     : 'else' ;
DEVICE   : 'device' ;
AS       : 'as' ;

// Unidades y Valores
TIME_UNIT : 's' | 'm' | 'h' ;
BOOL_VAL  : 'on' | 'off' | 'high' | 'low' ;

// Operadores
OP       : '>' | '<' | '==' | '!=' | '<=' | '>=' ;
ASSIGN   : '=' ;

// Identificadores y Literales
ID       : [a-zA-Z_] [a-zA-Z0-9_]* ;
NUMBER   : [0-9]+ ('.' [0-9]+)? ;
STRING   : '"' ( ~["\r\n] )* '"' ;

// Ignorar espacios y comentarios (Crucial para el Lexer)
WS       : [ \t\r\n]+ -> skip ;
COMMENT  : '//' ~[\r\n]* -> skip ; BLOCK_COMMENT: '/*' .*? '*/' -> skip ;
