package ast.types;

import ast.FuncInvocation;
import ast.expressions.*;

import java.util.List;

public abstract class AbstractType implements Type {

    @Override
    public Type arithmetic(Type type, Arithmetic ast) {
        if (type instanceof ErrorType) return type;

        return new ErrorType(ast.getLine(), ast.getColumn(),
                "Not supported arithmetic operation for types "
                        + this + " and " + type);
    }

    @Override
    public Type castsTo(Type type, Cast ast) {
        if (type instanceof ErrorType) return type;

        return new ErrorType(ast.getLine(), ast.getColumn(),
                "Not supported cast operation for types "
                        + this + " and " + type);
    }

    @Override
    public Type comparison(Type type, Comparison ast) {
        if (type instanceof ErrorType) return type;

        return new ErrorType(ast.getLine(), ast.getColumn(),
                "Not supported comparison operation for types "
                        + this + " and " + type);
    }

    @Override
    public Type dot(String field, FieldAccess ast) {
        return new ErrorType(ast.getLine(), ast.getColumn(),
                "Not supported dot operation for type "
                        + this);
    }

    @Override
    public Type squareBrackets(Type type, Indexing ast) {
        if (type instanceof ErrorType) return type;

        return new ErrorType(ast.getLine(), ast.getColumn(),
                "Not supported squareBrackets operation for types "
                        + this + " and " + type);
    }

    @Override
    public Type logical(Type type, Logical ast) {
        if (type instanceof ErrorType) return type;

        return new ErrorType(ast.getLine(), ast.getColumn(),
                "Not supported logical operation for types "
                        + this + " and " + type);
    }

    @Override
    public Type negation(Negation ast) {
        return new ErrorType(ast.getLine(), ast.getColumn(),
                "Not supported negation operation for type "
                        + this);
    }

    @Override
    public Type minus(UnaryMinus ast) {
        return new ErrorType(ast.getLine(), ast.getColumn(),
                "Not supported minus operation for type "
                        + this);
    }

    @Override
    public Type parenthesis(List<Expression> params, FuncInvocation ast) {
        return new ErrorType(ast.getLine(), ast.getColumn(),
                "Not supported parenthesis operation for type "
                        + this);
    }

    @Override
    public void assignableTo(Expression exp) {
        this.promotesTo(exp.getType());
        if (!exp.getLvalue())
            new ErrorType(exp.getLine(), exp.getColumn(),
                    "Left hand side cannot be assigned");
    }

    @Override
    public void mustBeCondition() {
        this.promotesTo(IntType.getInstance());
    }

    @Override
    public void readable() {
        this.isBuiltIn();
    }

    @Override
    public void writeable() {

    }

    @Override
    public void returns(Type type) {

    }

    @Override
    public Type promotesTo(Type type) {
        if (type instanceof ErrorType) return type;

        return new ErrorType(0, 0,
                "Cannot convert " + this + " to " + type);
    }

    @Override
    public boolean isBuiltIn() {
        return false;
    }

}
