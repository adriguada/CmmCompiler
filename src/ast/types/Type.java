package ast.types;

import ast.ASTNode;
import ast.FuncInvocation;
import ast.expressions.*;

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

    void assignableTo(Expression exp);
    void mustBeCondition();
    void readable();
    void writeable();
    void returns(Type type);

    boolean promotesTo(Type type);
    boolean isBuiltIn();
}
