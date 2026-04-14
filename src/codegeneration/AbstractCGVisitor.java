package codegeneration;

import ast.FuncInvocation;
import ast.Program;
import ast.definitions.FuncDefinition;
import ast.definitions.VarDefinition;
import ast.expressions.*;
import ast.statements.*;
import ast.types.*;
import semantic.Visitor;

public abstract class AbstractCGVisitor implements Visitor<Void, String> {
    @Override
    public String visit(Program ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(VarDefinition ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(FuncDefinition ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(Arithmetic ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(Cast ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(CharLiteral ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(Comparison ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(DoubleLiteral ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(FieldAccess ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(Indexing ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(IntLiteral ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(Logical ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(Negation ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(UnaryMinus ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(Variable ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(Assignment ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(IfElse ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(Read ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(Return ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(While ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(Write ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(FuncInvocation ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(ArrayType ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(CharType ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(DoubleType ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(ErrorType ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(FunctionType ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(IntType ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(RecordType ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(RecordField ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String visit(VoidType ast, Void param) {
        assert false: "Unsupported operation";
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
