grammar Cmm;

@header {
    import ast.*;
    import ast.definitions.*;
    import ast.statements.*;
    import ast.expressions.*;
    import ast.types.*;
}

program: definition+ 'void' 'main' '(' (builtin ID (',' builtin ID)*)? ')' '{'(varDefiniton|statement)*'}' EOF
       ;

definition: (type | 'void') ID '(' (builtin ID (',' builtin ID)*)? ')' '{'(varDefiniton|statement)*'}'
          | varDefiniton
          ;

varDefiniton: type ID (',' ID)* ';'
            ;

type returns [Type ast]
     locals [List<RecordField> fields]:
      'struct' '{' (type id1=ID { $fields.add(new RecordField($type.getLine(), $type.getCharPositionInLine()+1, $type.ast, $id1.text)); }
      (',' id2=ID { $fields.add(new RecordField($type.getLine(), $type.getCharPositionInLine()+1, $type.ast, $id2.text)); } )* ';')* '}'
      { $ast = new RecordType($fields); }
    | type '[' e1=expression ']'    { $ast = new ArrayType($type.ast, $e1.ast); }
    | builtin    { $ast = $builtin.ast; }
    ;

builtin returns [Type ast]:
         'char'    { $ast = new CharType(); }
       | 'int'    { $ast = new IntType(); }
       | 'double'    { $ast = new DoubleType(); }
       ;

statement returns [Statement ast]
          locals [List<Expression> expressions]:
           'return' e1=expression ';'    { $ast = new Return($e1.getLine(), $e1.getCharPositionInLine()+1, $e1.ast); }
         | 'read' e1=expression    { $expressions.add($e1.ast); } (',' e2=expression { $expressions.add($e2.ast); } )* ';'
            { $ast = new Read($ast.getLine(), $ast.getCharPositionInLine()+1, $expressions); }
         | 'write' e1=expression    { $expressions.add($e1.ast); } (',' e2=expression { $expressions.add($e2.ast); } )* ';'
                     { $ast = new Write($ast.getLine(), $ast.getCharPositionInLine()+1, $expressions); }
         | 'while' '(' e1=expression ')' block    { $ast = new While($e1.getLine(), $e1.getCharPositionInLine()+1, $e1.ast, $block.ast); }
         | 'if' '(' e1=expression ')' b1=block { $ast = new IfElse($e1.getLine(), $e1.getCharPositionInLine()+1, $e1.ast, $b1.ast); }
         ('else' b2=block)? // TODO
         | e1=expression '=' e2=expression ';'
         | ID '(' (e1=expression (',' e2=expression)*)? ')' ';'
         ;

expression returns [Expressions ast]:
            '(' e1=expression ')'    { $ast = $e1.ast; }
          | '(' bi=builtin ')' e1=expression    { $ast = new Cast($bi.getLine(), $bi.getCharPositionInLine()+1, $bi.ast, $e1.ast); }
          | funcInvocation    { $ast = $funcInvocation.ast; }
          | e1=expression '[' e2=expression ']'    { $ast = new Indexing($e1.getLine(), $e1.getCharPositionInLine()+1, $e1.ast, $e2.ast); }
          | e1=expression '.' ID    { $ast = new FieldAccess($e1.getLine(), $e1.getCharPositionInLine()+1, $e1.ast, $ID.text); }
          | e1=expression op=('*'|'/'|'%') e2=expression    { $ast = new Arithmetic($e1.getLine(), $e1.getCharPositionInLine()+1, $e1.ast, $op.text, $e2.ast); }
          | e1=expression op=('+'|'-') e2=expression    { $ast = new Arithmetic($e1.getLine(), $e1.getCharPositionInLine()+1, $e1.ast, $op.text, $e2.ast); }
          | e1=expression op=('>'|'<'|'=='|'<='|'>='|'!=') e2=expression    { $ast = new Comparison($e1.getLine(), $e1.getCharPositionInLine()+1, $e1.ast, $op.text, $e2.ast); }
          | e1=expression op=('||'|'&&') e2=expression    { $ast = new Logical($e1.getLine(), $e1.getCharPositionInLine()+1, $e1.ast, $op.text, $e2.ast); }
          | '-' e1=expression    { $ast = new UnaryMinus($e1.getLine(), $e1.getCharPositionInLine()+1, $e1.ast); }
          | '!' e1=expression    { $ast = new Negation($e1.getLine(), $e1.getCharPositionInLine()+1, $e1.ast); }
          | ID    { $ast = new Variable($ID.getLine(), $ID.getCharPositionInLine()+1, $ID.text); }
          | i1=INT_CONSTANT    { $ast = new IntLiteral($i1.getLine(), $i1.getCharPositionInLine()+1, LexerHelper.lexemeToInt($i1.text)); }
          | r1=REAL_CONSTANT    { $ast = new DoubleLiteral($r1.getLine(), $r1.getCharPositionInLine()+1, LexerHelper.lexemeToDouble($r1.text)); }
          | c1=CHAR_CONSTANT    { $ast = new CharLiteral($c1.getLine(), $c1.getCharPositionInLine()+1, LexerHelper.lexemeToChar($c1.text)); }
          ;

funcInvocation returns [FuncInvocation ast]
               locals [List<Expression> params = new ArrayList<Expression>()]:
                ID '(' (e1=expression { $params.add($e1.ast); } (',' e2=expression { $params.add($e2.ast); } )*)? ')'
                    { $ast = new FuncInvocation($ID.getLine(), $ID.getCharPositionInLine()+1, $ID.text, $params); }
              ;

block returns [List<Statement> ast = new ArrayList<>()]:
       statement { $ast.add($statement.ast); }
     | '{' (statement { $ast.add($statement.ast); } )* '}'
     ;

ID: '_' (DIGIT | LETTER | '_')* (DIGIT | LETTER)+
          | LETTER (DIGIT | LETTER | '_')*
          ;

INT_CONSTANT: [1-9] DIGIT*
            | '0'
            ;

CHAR_CONSTANT: '\'' '\\' INT_CONSTANT '\'' // '\123'
             | '\'' '\\' [tn] '\''         // '\n'
             | '\'' . '\''                 // 'a'
             ;

REAL_CONSTANT: DIGIT+ '.' DIGIT* MANTISSA? // 1.e2
             | DIGIT* '.' DIGIT+ MANTISSA? // .1e2
             | DIGIT+ MANTISSA             // 1e2
             ;

WHITE_SPACE: [ \n\r\t]+ -> skip
           ;

LINE_COMMENT: '//' ~[\n\r]* -> skip
            ;
BLOCK_COMMENT: '/*' .*? '*/' -> skip
                  ;

fragment MANTISSA: [eE] [+-]? DIGIT+
                 ;

fragment DIGIT: [0-9]
              ;

fragment LETTER: [a-zA-Z]
               ;