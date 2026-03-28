package semantic;

import ast.FuncInvocation;
import ast.definitions.FuncDefinition;
import ast.expressions.*;
import ast.statements.Assignment;
import ast.statements.Read;
import ast.types.*;

public class TypeCheckingVisitor extends AbstractVisitor<FunctionType, Void> {

    // Definitions
    @Override
    public Void visit(FuncDefinition funcDef, FunctionType arg) {

        funcDef.type.accept(this, arg);
        funcDef.vars.forEach(var -> var.accept(this, arg));
        funcDef.stmts.forEach(stmt ->
                stmt.accept(this, (FunctionType) funcDef.type)); // Inherited attribute

        return null;
    }

    // Expressions -------------------------------------------------------------
    @Override
    public Void visit(Arithmetic exp, FunctionType arg) {
        exp.left.accept(this, arg);
        exp.right.accept(this, arg);

        exp.type = exp.left.getType().arithmetic(exp.right.getType(), exp);

        return null;
    }

    @Override
    public Void visit(Cast exp, FunctionType ast) {
        exp.casting.accept(this, ast);
        exp.castType.accept(this, ast);

        exp.type = exp.casting.getType().castsTo(exp.castType, exp);

        return null;
    }

    @Override
    public Void visit(Comparison exp, FunctionType arg) {
        exp.left.accept(this, arg);
        exp.right.accept(this, arg);

        exp.type = exp.left.getType().comparison(exp.right.getType(), exp);

        return null;
    }

    @Override
    public Void visit(FieldAccess exp, FunctionType param) {
        exp.accessing.accept(this, null);

        exp.setLvalue(true);
        exp.type = exp.accessing.getType().dot(exp.field, exp);

        return null;
    }

    @Override
    public Void visit(Indexing exp, FunctionType param) {
        exp.indexing.accept(this, null);
        exp.index.accept(this, null);

        exp.setLvalue(true);
        exp.type = exp.indexing.getType().squareBrackets(exp.index.getType(), exp);

        return null;
    }

    @Override
    public Void visit(Logical exp, FunctionType arg) {
        exp.left.accept(this, arg);
        exp.right.accept(this, arg);

        exp.type = exp.left.getType().logical(exp.right.getType(), exp);

        return null;
    }

    @Override
    public Void visit(Negation exp, FunctionType arg) {
        exp.expression.accept(this, arg);

        exp.type = exp.expression.getType().negation(exp);

        return null;
    }

    @Override
    public Void visit(UnaryMinus exp, FunctionType arg) {
        exp.expression.accept(this, arg);

        exp.type = exp.expression.getType().minus(exp);

        return null;
    }

    @Override
    public Void visit(Variable exp, FunctionType param) {
        exp.setLvalue(true);
        exp.type = exp.definition.getType();

        return null;
    }

    @Override
    public Void visit(FuncInvocation exp, FunctionType arg) {
        exp.name.accept(this, arg);
        exp.params.forEach(param -> param.accept(this, arg));

        exp.type = exp.name.getType().parenthesis(exp.params, exp);

        return null;
    }

    @Override
    public Void visit(IntLiteral exp, FunctionType arg) {
        exp.type = IntType.getInstance();

        return null;
    }

    @Override
    public Void visit(CharLiteral exp, FunctionType arg) {
        exp.type = CharType.getInstance();

        return null;
    }

    @Override
    public Void visit(DoubleLiteral exp, FunctionType arg) {
        exp.type = DoubleType.getInstance();

        return null;
    }

    // Statements --------------------------------------------------------------
    @Override
    public Void visit(Assignment assignment, FunctionType param) {
        assignment.left.accept(this, null);
        assignment.right.accept(this, null);

        if (!assignment.left.getLvalue()) {
            new ErrorType(assignment.left.getLine(), assignment.left.getColumn(),
                    ("Expression " +
                            assignment.left.getClass().getSimpleName() +
                            " cannot be on the left side of assignment"));
        }

        return null;
    }

    @Override
    public Void visit(Read read, FunctionType param) {
        read.expression.accept(this, null);

        if (!read.expression.getLvalue()) {
            new ErrorType(read.expression.getLine(), read.expression.getColumn(),
                    ("Cannot read a value and insert it into expression " +
                            read.expression.getClass().getSimpleName()));
        }

        return null;
    }

    // Types -------------------------------------------------------------------

}
