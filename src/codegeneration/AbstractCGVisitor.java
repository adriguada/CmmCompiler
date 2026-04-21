package codegeneration;

import ast.FuncInvocation;
import ast.Program;
import ast.definitions.FuncDefinition;
import ast.definitions.VarDefinition;
import ast.expressions.*;
import ast.statements.*;
import ast.types.*;
import semantic.Visitor;

public abstract class AbstractCGVisitor implements Visitor<Void, Void> {
    @Override
    public Void visit(Program ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(VarDefinition ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(FuncDefinition ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(Arithmetic ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(Cast ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(CharLiteral ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(Comparison ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(DoubleLiteral ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(FieldAccess ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(Indexing ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(IntLiteral ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(Logical ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(Negation ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(UnaryMinus ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(Variable ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(Assignment ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(IfElse ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(Read ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(Return ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(While ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(Write ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(FuncInvocation ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(ArrayType ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(CharType ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(DoubleType ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(ErrorType ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(FunctionType ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(IntType ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(RecordType ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(RecordField ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Void visit(VoidType ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
