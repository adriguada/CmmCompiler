package codegeneration;

import ast.FuncInvocation;
import ast.Program;
import ast.definitions.FuncDefinition;
import ast.definitions.VarDefinition;
import ast.expressions.*;
import ast.statements.*;
import ast.types.*;
import semantic.Visitor;

public abstract class AbstractCGVisitor<TP, TR> implements Visitor<TP, TR> {
    @Override
    public TR visit(Program ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(VarDefinition ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(FuncDefinition ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(Arithmetic ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(Cast ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(CharLiteral ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(Comparison ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(DoubleLiteral ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(FieldAccess ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(Indexing ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(IntLiteral ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(Logical ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(Negation ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(UnaryMinus ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(Variable ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(Assignment ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(CompAssignment ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(IfElse ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(Read ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(Return ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(While ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(Write ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(FuncInvocation ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(ArrayType ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(CharType ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(DoubleType ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(ErrorType ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(FunctionType ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(IntType ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(RecordType ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(RecordField ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public TR visit(VoidType ast, TP param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
