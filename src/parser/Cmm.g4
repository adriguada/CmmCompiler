grammar Cmm;

@header {
    import ast.*;
    import ast.definitions.*;
    import ast.statements.*;
    import ast.expressions.*;
    import ast.types.*;
    import ast.expStmt.*;
}

program returns [Program ast]
        locals [List<Definition> defs = new ArrayList<>()]:

         (def=definitions {$defs.addAll($def.ast); } )*
         main
         EOF
         { $ast = new Program($main.ast, $defs); }
       ;

main returns [FuncDefinition ast]
            locals [List<VarDefinition> params = new ArrayList<>(),
                    List<Statement> stmts = new ArrayList<>(),
                    List<VarDefinition> vars = new ArrayList<>()]:

             'void' id='main' '(' (bi1=builtin id1=ID { $params.add(new VarDefinition($id1.getLine(), $id1.getCharPositionInLine()+1, $bi1.ast, $id1.text)); }
             (',' bi2=builtin id2=ID { $params.add(new VarDefinition($id2.getLine(), $id2.getCharPositionInLine()+1, $bi2.ast, $id2.text)); } )*)? ')'
             '{'(vd=varDefinitions { $vars.addAll($vd.ast); } | st=statements { $stmts.addAll($st.ast); } )* '}'
             { $ast = new FuncDefinition($id.getLine(), $id.getCharPositionInLine()+1, new VoidType(), $id.text, $params, $stmts, $vars); }
           ;

definitions returns [List<Definition> ast = new ArrayList<>()]
           locals [List<VarDefinition> params = new ArrayList<>(),
                   List<Statement> stmts = new ArrayList<>(),
                   List<VarDefinition> vars = new ArrayList<>(),
                   Type returnType]:

            (type { $returnType = $type.ast; } | 'void' { $returnType = new VoidType(); } )
            id=ID '(' (bi1=builtin id1=ID { $params.add(new VarDefinition($id1.getLine(), $id1.getCharPositionInLine()+1, $bi1.ast, $id1.text)); }
            (',' bi2=builtin id2=ID { $params.add(new VarDefinition($id2.getLine(), $id2.getCharPositionInLine()+1, $bi2.ast, $id2.text)); } )*)? ')'
            '{'(vd=varDefinitions { $vars.addAll($vd.ast); } | st=statements { $stmts.addAll($st.ast); } )* '}'
            { $ast.add(new FuncDefinition($id.getLine(), $id.getCharPositionInLine()+1, $returnType, $id.text, $params, $stmts, $vars)); }
          | varDefinitions    { $ast.addAll($varDefinitions.ast); }
          ;

varDefinitions returns [List<VarDefinition> ast = new ArrayList<>()]:
                type id1=ID { $ast.add(new VarDefinition($id1.getLine(), $id1.getCharPositionInLine()+1, $type.ast, $id1.text)); }
                (',' id2=ID { $ast.add(new VarDefinition($id2.getLine(), $id2.getCharPositionInLine()+1, $type.ast, $id2.text)); } )* ';'
              ;

type returns [Type ast]
     locals [List<RecordField> fields = new ArrayList<>(),
             RecordField rfield]:

      'struct' '{' (type id1=ID {
                                    $rfield = new RecordField($id1.getLine(), $id1.getCharPositionInLine()+1, $type.ast, $id1.text);
                                    if ($fields.contains($rfield))
                                        new ErrorType($id1.getLine(), $id1.getCharPositionInLine()+1, ("Field '" + $id1.text + "' has already been defined in this record"));
                                    else
                                        $fields.add($rfield);
                                }
      (',' id2=ID {
                        $rfield = new RecordField($id2.getLine(), $id2.getCharPositionInLine()+1, $type.ast, $id2.text);
                        if ($fields.contains($rfield))
                            new ErrorType($id2.getLine(), $id2.getCharPositionInLine()+1, ("Field '" + $id2.text + "' has already been defined in this record"));
                        else
                            $fields.add($rfield);
                  } )* ';')* '}'
      { $ast = new RecordType($fields); }
    | t1=type '[' e1=expression ']'    {
                                            if ($e1.ast instanceof IntLiteral)
                                                if (((IntLiteral) $e1.ast).value >= 0)
                                                    $ast = ArrayType.create($t1.ast, $e1.ast);
                                                else
                                                    new ErrorType($e1.ast.getLine(), $e1.ast.getColumn(), "The size of an array must be a positive number");
                                            else
                                                new ErrorType($e1.ast.getLine(), $e1.ast.getColumn(), "The size of an array must be an int");
                                       }
    | builtin    { $ast = $builtin.ast; }
    ;

builtin returns [Type ast]:
         'char'    { $ast = CharType.getInstance(); }
       | 'int'    { $ast = IntType.getInstance(); }
       | 'double'    { $ast = DoubleType.getInstance(); }
       ;

statements returns [List<Statement> ast = new ArrayList<>()]:

           stmt='return' e1=expression ';'    { $ast.add(new Return($stmt.getLine(), $stmt.getCharPositionInLine()+1, $e1.ast)); }
         | stmt='read' e1=expression    { $ast.add(new Read($stmt.getLine(), $stmt.getCharPositionInLine()+1, $e1.ast)); }
         (',' e2=expression { $ast.add(new Read($stmt.getLine(), $stmt.getCharPositionInLine()+1, $e2.ast)); } )* ';'
         | stmt='write' e1=expression    { $ast.add(new Write($stmt.getLine(), $stmt.getCharPositionInLine()+1, $e1.ast)); }
         (',' e2=expression { $ast.add(new Write($stmt.getLine(), $stmt.getCharPositionInLine()+1, $e2.ast)); } )* ';'
         | stmt='while' '(' e1=expression ')' block    { $ast.add(new While($stmt.getLine(), $stmt.getCharPositionInLine()+1, $e1.ast, $block.ast)); }
         | stmt='if' '(' e1=expression ')' b1=block    { $ast.add(new IfElse($stmt.getLine(), $stmt.getCharPositionInLine()+1, $e1.ast, $b1.ast)); }
         | stmt='if' '(' e1=expression ')' b1=block 'else' b2=block    { $ast.add(new IfElse($stmt.getLine(), $stmt.getCharPositionInLine()+1, $e1.ast, $b1.ast, $b2.ast)); }
         | e1=expression op=('+'|'-'|'*'|'/'|'%'|'&'|'|') '=' e2=expression ';'    { $ast.add(new CompAssignment($e1.ast.getLine(), $e1.ast.getColumn(), $e1.ast, $op.text, $e2.ast)); }
     //  | <assoc=right> e1=expression '=' e2=expression ';'    { $ast.add(new Assignment($e1.ast.getLine(), $e1.ast.getColumn(), $e1.ast, $e2.ast)); }
     //  | funcInvocation ';'    { $ast.add($funcInvocation.ast); }
         | e1=expression ';' { $ast.add((Statement) $e1.ast); } // This is for those statements that are also expressions
         ;

expression returns [Expression ast]:
            '(' e1=expression ')'    { $ast = $e1.ast; }
          | '(' bi=builtin ')' e1=expression    { $ast = new Cast($e1.ast.getLine(), $e1.ast.getColumn(), $bi.ast, $e1.ast); }
          | funcInvocation    { $ast = $funcInvocation.ast; }
          | e1=expression '[' e2=expression ']'    { $ast = new Indexing($e1.ast.getLine(), $e1.ast.getColumn(), $e1.ast, $e2.ast); }
          | e1=expression '.' ID    { $ast = new FieldAccess($e1.ast.getLine(), $e1.ast.getColumn(), $e1.ast, $ID.text); }
          | op=('++'|'--') e1=expression    { $ast = new Increment($e1.ast.getLine(), $e1.ast.getColumn(), $op.text, $e1.ast, null); }
          | e1=expression op=('++'|'--')    { $ast = new Increment($e1.ast.getLine(), $e1.ast.getColumn(), null, $e1.ast, $op.text); }
          | e1=expression op=('*'|'/'|'%') e2=expression    { $ast = new Arithmetic($e1.ast.getLine(), $e1.ast.getColumn(), $e1.ast, $op.text, $e2.ast); }
          | e1=expression op=('+'|'-') e2=expression    { $ast = new Arithmetic($e1.ast.getLine(), $e1.ast.getColumn(), $e1.ast, $op.text, $e2.ast); }
          | e1=expression op=('>'|'<'|'=='|'<='|'>='|'!=') e2=expression    { $ast = new Comparison($e1.ast.getLine(), $e1.ast.getColumn(), $e1.ast, $op.text, $e2.ast); }
          | e1=expression op=('||'|'&&') e2=expression    { $ast = new Logical($e1.ast.getLine(), $e1.ast.getColumn(), $e1.ast, $op.text, $e2.ast); }
          | <assoc=right> e1=expression '?' e2=expression ':' e3=expression    { $ast = new TernaryOp($e1.ast.getLine(), $e1.ast.getColumn(), $e1.ast, $e2.ast, $e3.ast); }
          | '-' e1=expression    { $ast = new UnaryMinus($e1.ast.getLine(), $e1.ast.getColumn(), $e1.ast); }
          | '!' e1=expression    { $ast = new Negation($e1.ast.getLine(), $e1.ast.getColumn(), $e1.ast); }
          | <assoc=right> e1=expression '=' e2=expression    { $ast = new Assignment($e1.ast.getLine(), $e1.ast.getColumn(), $e1.ast, $e2.ast); }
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
       statements { $ast.addAll($statements.ast); }
     | '{' (statements { $ast.addAll($statements.ast); } )* '}'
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