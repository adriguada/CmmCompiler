package ast.types;

import ast.expressions.*;
import semantic.Visitor;

public class IntType extends AbstractType {

    private static IntType instance;

    public static IntType getInstance() {
        if (instance == null) {
            instance = new IntType();
        }
        return instance;
    }

    @Override
    public Type arithmetic(Type type, Arithmetic ast) {
        if (type instanceof ErrorType)
            return type;

        // %
        if (ast.operator.equals("%")) {
            if (type.equals(CharType.getInstance()) ||
                    type.equals(IntType.getInstance()))
                return IntType.getInstance();
            return new ErrorType(ast.getLine(),
                    ast.getColumn(),
                    "Not supported % operation for type " + type);
        }

        // +, -, *, /
        if (type.equals(DoubleType.getInstance()))
            return DoubleType.getInstance();
        if (type.equals(IntType.getInstance())
                || type.equals(CharType.getInstance()))
            return IntType.getInstance();

        return new ErrorType(ast.getLine(), ast.getColumn(),
                "Not supported " + ast.operator + " operation for type " + type);
    }

    @Override
    public Type comparison(Type type, Comparison ast) {
        if (type instanceof ErrorType)
            return type;

        if (type.equals(IntType.getInstance())
                || type.equals(CharType.getInstance())
                || type.equals(DoubleType.getInstance()))
            return IntType.getInstance();

        return new ErrorType(ast.getLine(), ast.getColumn(),
                "Not supported " + ast.operator + " operation for type " + type);
    }

    @Override
    public Type logical(Type type, Logical ast) {
        if (type instanceof ErrorType)
            return type;

        if (type.promotesTo(IntType.getInstance()))
            return IntType.getInstance();

        return new ErrorType(ast.getLine(), ast.getColumn(),
                "Not supported " + ast.operator + " operation for type " + type);
    }

    @Override
    public Type minus(UnaryMinus ast) {
        return IntType.getInstance();
    }

    @Override
    public Type negation(Negation ast) {
        return IntType.getInstance();
    }

    @Override
    public boolean promotesTo(Type type) {
        return type.equals(IntType.getInstance()) ||
                type.equals(DoubleType.getInstance());
    }

    @Override
    public boolean isBuiltIn() {
        return true;
    }

    @Override
    public int numberOfBytes() {
        return 2;
    }

    @Override
    public String suffix() {
        return "i";
    }

    @Override
    public String convertTo(Type type) {
        if (type.equals(IntType.getInstance()))
            return "";
        if (type.equals(DoubleType.getInstance()))
            return "i2f" + "\n";
        else if (type.equals(CharType.getInstance()))
            return "i2b" + "\n";
        else {
            assert false : "Cannot convert from " + this + " to " + type;
            return null;
        }
    }

    @Override
    public Type superType(Type type) {
        if (type.equals(CharType.getInstance())
            || type.equals(IntType.getInstance()))
            return instance;
        if (type.equals(DoubleType.getInstance()))
            return type;
        else {
            assert false : "Not supported superType operation for " + type;
            return null;
        }
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }

    @Override
    public String toString() {
        return "IntType";
    }
}
