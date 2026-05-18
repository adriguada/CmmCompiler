package codegeneration;

import ast.expStmt.Assignment;
import ast.expStmt.FuncInvocation;
import ast.Program;
import ast.definitions.FuncDefinition;
import ast.definitions.VarDefinition;
import ast.expStmt.Increment;
import ast.expressions.*;
import ast.statements.*;
import ast.types.*;
import semantic.Visitor;

public abstract class AbstractCGVisitor<TP, TR> implements Visitor<TP, TR> {

    @Override
    public TR visit(Program ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(VarDefinition ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(FuncDefinition ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(Arithmetic ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(Cast ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(CharLiteral ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(Comparison ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(DoubleLiteral ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(FieldAccess ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(Indexing ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(IntLiteral ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(Logical ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(Negation ast, TP param) {
        return unsupported();
    }
    
    @Override
    public TR visit(TernaryOp ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(UnaryMinus ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(Variable ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(Assignment ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(CompAssignment ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(IfElse ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(Read ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(Return ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(While ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(Write ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(FuncInvocation ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(Increment ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(ArrayType ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(CharType ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(DoubleType ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(ErrorType ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(FunctionType ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(IntType ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(RecordType ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(RecordField ast, TP param) {
        return unsupported();
    }

    @Override
    public TR visit(VoidType ast, TP param) {
        return unsupported();
    }

    private TR unsupported() {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
