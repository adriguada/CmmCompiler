package ast.types;

import ast.expressions.*;
import semantic.Visitor;

public class DoubleType extends AbstractType {

    private static DoubleType instance;

    public static DoubleType getInstance() {
        if (instance == null) {
            instance = new DoubleType();
        }
        return instance;
    }

    @Override
    public Type arithmetic(Type type, Arithmetic ast) {
        if (type instanceof ErrorType)
            return type;

        // %
        if (ast.operator.equals("%"))
            return new ErrorType(ast.getLine(), ast.getColumn(),
                    "Not supported % operation for type " + this);

        // +, -, *, /
        if (type.equals(IntType.getInstance())
                || type.equals(DoubleType.getInstance())
                || type.equals(CharType.getInstance()))
            return DoubleType.getInstance();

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
    public Type minus(UnaryMinus ast) {
        return DoubleType.getInstance();
    }

    @Override
    public boolean promotesTo(Type type) {
        return type.equals(DoubleType.getInstance());
    }

    @Override
    public boolean isBuiltIn() {
        return true;
    }

    @Override
    public int numberOfBytes() {
        return 4;
    }

    @Override
    public String suffix() {
        return "f";
    }

    @Override
    public String convertTo(Type type) {
        if (type.equals(CharType.getInstance()))
            return "f2i" + "\n" + IntType.getInstance().convertTo(type);
        if (type.equals(DoubleType.getInstance()))
            return "";
        if (type.equals(IntType.getInstance()))
            return "f2i" + "\n";
        else {
            assert false : "Cannot convert from " + this + " to " + type;
            return null;
        }
    }

    @Override
    public Type superType(Type type) {
        if (type.equals(CharType.getInstance())
            || type.equals(IntType.getInstance())
            || type.equals(DoubleType.getInstance()))
            return instance;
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
        return "DoubleType";
    }
}
