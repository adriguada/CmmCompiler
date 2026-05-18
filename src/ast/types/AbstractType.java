package ast.types;

import ast.expStmt.FuncInvocation;
import ast.expStmt.Increment;
import ast.expressions.*;
import ast.statements.CompAssignment;
import ast.statements.Statement;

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
        if (isBuiltIn()) return type;
        return new ErrorType(ast.getLine(), ast.getColumn(),
                "Not supported cast to " + this);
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
                "Not supported indexing operation for types "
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
    public Type ternary(Type first, Type second, TernaryOp exp) {
        if (first instanceof ErrorType) return first;
        if (second instanceof ErrorType) return second;

        this.mustBeCondition(exp);

        return first.superType(second);
    }

    @Override
    public Type assignment(Type type, Statement statement) {
        if (type instanceof ErrorType) return type;

        if (!isBuiltIn())
            new ErrorType(statement.getLine(), statement.getColumn(),
                    "Right hand expression must be a built-in type, "
                            + "but is " + this);

        else if (!promotesTo(type))
            new ErrorType(statement.getLine(), statement.getColumn(),
                    "Right hand expression must be a subtype of "
                            + type + ", but is " + this);

        return type;
    }

    @Override
    public Type increment(Increment exp) {
        return new ErrorType(exp.getLine(), exp.getColumn(),
                "Not supported incrementation operation for type " + this);
    }

    @Override
    public void compoundAssignableTo(Type type, CompAssignment statement) {
        Type compoundType = null;

        switch (statement.operator) {
            case "+": case "-": case "*": case "/": case "%":
                compoundType = arithmetic(type, new Arithmetic(statement.getLine(), statement.getColumn(),
                        statement.left, statement.operator, statement.right));
                break;
            case "&": case "|":
                compoundType = logical(type, new Logical(statement.getLine(), statement.getColumn(),
                        statement.left, statement.operator.repeat(2), statement.right));
                break;
            default:
                assert false : "Unknown operator " + statement.operator;
        }

        compoundType.assignment(type, statement);
    }

    @Override
    public void mustBeCondition(Expression expression) {
        if (!promotesTo(IntType.getInstance()))
            new ErrorType(expression.getLine(), expression.getColumn(),
                    "Condition must be a subtype of IntType, but is " + this);
    }

    @Override
    public void readable(Expression expression) {
        if (!isBuiltIn())
            new ErrorType(expression.getLine(), expression.getColumn(),
                    "Only built-in types can be read, not " + this);
    }

    @Override
    public void writeable(Expression expression) {
        readable(expression);
    }

    @Override
    public void returns(Type type, Expression expression) {
        if (type instanceof ErrorType) return;

        if (!promotesTo(type))
            new ErrorType(expression.getLine(), expression.getColumn(),
                    "Returned type must be " + type + ", but is " + this);
    }

    @Override
    public boolean promotesTo(Type type) {
        return false;
    }

    @Override
    public boolean isBuiltIn() {
        return false;
    }

    @Override
    public String suffix() {
        assert false: "No suffix for type " + this;
        return null;
    }

    @Override
    public Type superType(Type type) {
        assert false: "Not supported superType operation for " + this;
        return null;
    }

}
