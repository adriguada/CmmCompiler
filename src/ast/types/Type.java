package ast.types;

import ast.ASTNode;
import ast.expStmt.FuncInvocation;
import ast.expStmt.Increment;
import ast.expressions.*;
import ast.statements.CompAssignment;
import ast.statements.Statement;

import java.util.List;

public interface Type extends ASTNode {

    Type arithmetic(Type type, Arithmetic ast);
    Type castsTo(Type type, Cast ast);
    Type comparison(Type type, Comparison ast);
    Type dot(String field, FieldAccess ast);
    Type squareBrackets(Type type, Indexing ast);
    Type logical(Type type, Logical ast);
    Type negation(Negation ast);
    Type minus(UnaryMinus ast);
    Type parenthesis(List<Expression> params, FuncInvocation ast);
    Type ternary(Type first, Type second, TernaryOp ast);
    Type assignment(Type type, Statement statement);
    Type increment(Increment ast);

    void compoundAssignableTo(Type type, CompAssignment statement);
    void mustBeCondition(Expression expression);
    void readable(Expression expression);
    void writeable(Expression expression);
    void returns(Type type, Expression expression);

    boolean promotesTo(Type type);
    boolean isBuiltIn();

    int numberOfBytes();

    String suffix();
    Type superType(Type type);
}
