package semantic;

import ast.*;
import ast.definitions.FuncDefinition;
import ast.definitions.VarDefinition;
import ast.expStmt.Assignment;
import ast.expStmt.FuncInvocation;
import ast.expStmt.Increment;
import ast.expressions.*;
import ast.statements.*;
import ast.types.*;

public interface Visitor<TP, TR> {

    // Program
    TR visit(Program ast, TP param);

    // Definitions
    TR visit(VarDefinition ast, TP param);
    TR visit(FuncDefinition ast, TP param);

    // Expressions
    TR visit(Arithmetic ast, TP param);
    TR visit(Cast ast, TP param);
    TR visit(CharLiteral ast, TP param);
    TR visit(Comparison ast, TP param);
    TR visit(DoubleLiteral ast, TP param);
    TR visit(FieldAccess ast, TP param);
    TR visit(Indexing ast, TP param);
    TR visit(IntLiteral ast, TP param);
    TR visit(Logical ast, TP param);
    TR visit(Negation ast, TP param);
    TR visit(TernaryOp ast, TP param);
    TR visit(UnaryMinus ast, TP param);
    TR visit(Variable ast, TP param);

    // Statements
    TR visit(CompAssignment ast, TP param);
    TR visit(IfElse ast, TP param);
    TR visit(Read ast, TP param);
    TR visit(Return ast, TP param);
    TR visit(While ast, TP param);
    TR visit(Write ast, TP param);

    // Expression and Statement
    TR visit(FuncInvocation ast, TP param);
    TR visit(Assignment ast, TP param);
    TR visit(Increment ast, TP param);

    // Types
    TR visit(ArrayType ast, TP param);
    TR visit(CharType ast, TP param);
    TR visit(DoubleType ast, TP param);
    TR visit(ErrorType ast, TP param);
    TR visit(FunctionType ast, TP param);
    TR visit(IntType ast, TP param);
    TR visit(RecordType ast, TP param);
    TR visit(RecordField ast, TP param);
    TR visit(VoidType ast, TP param);
}
