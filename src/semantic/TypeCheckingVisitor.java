package semantic;

import ast.expStmt.Assignment;
import ast.expStmt.FuncInvocation;
import ast.definitions.FuncDefinition;
import ast.expStmt.Increment;
import ast.expressions.*;
import ast.statements.*;
import ast.types.*;

public class TypeCheckingVisitor extends AbstractVisitor<Type, Void> {

    // Definitions
    @Override
    public Void visit(FuncDefinition funcDef, Type arg) {

        funcDef.type.accept(this, null);
        funcDef.vars.forEach(var -> var.accept(this, null));
        funcDef.stmts.forEach(stmt ->
                stmt.accept(this, ((FunctionType) funcDef.type).returnType)); // Inherited attribute

        return null;
    }

    // Expressions -------------------------------------------------------------
    @Override
    public Void visit(Arithmetic exp, Type arg) {
        exp.left.accept(this, null);
        exp.right.accept(this, null);

        exp.type = exp.left.getType().arithmetic(exp.right.getType(), exp);

        return null;
    }

    @Override
    public Void visit(Cast exp, Type arg) {
        exp.casting.accept(this, null);
        exp.castType.accept(this, null);

        exp.type = exp.casting.getType().castsTo(exp.castType, exp);

        return null;
    }

    @Override
    public Void visit(Comparison exp, Type arg) {
        exp.left.accept(this, null);
        exp.right.accept(this, null);

        exp.type = exp.left.getType().comparison(exp.right.getType(), exp);

        return null;
    }

    @Override
    public Void visit(FieldAccess exp, Type arg) {
        exp.accessing.accept(this, null);

        exp.setLvalue(true);
        exp.type = exp.accessing.getType().dot(exp.field, exp);

        return null;
    }

    @Override
    public Void visit(Indexing exp, Type arg) {
        exp.indexing.accept(this, null);
        exp.index.accept(this, null);

        exp.setLvalue(true);
        exp.type = exp.indexing.getType().squareBrackets(exp.index.getType(), exp);

        return null;
    }

    @Override
    public Void visit(Logical exp, Type arg) {
        exp.left.accept(this, null);
        exp.right.accept(this, null);

        exp.type = exp.left.getType().logical(exp.right.getType(), exp);

        return null;
    }

    @Override
    public Void visit(Negation exp, Type arg) {
        exp.expression.accept(this, null);

        exp.type = exp.expression.getType().negation(exp);

        return null;
    }

    @Override
    public Void visit(TernaryOp exp, Type arg) {
        exp.condition.accept(this, null);
        exp.first.accept(this, null);
        exp.second.accept(this, null);

        exp.type = exp.condition.getType()
                .ternary(exp.first.getType(),
                        exp.second.getType(), exp);

        return null;
    }

    @Override
    public Void visit(UnaryMinus exp, Type arg) {
        exp.expression.accept(this, null);

        exp.type = exp.expression.getType().minus(exp);

        return null;
    }

    @Override
    public Void visit(Variable exp, Type arg) {
        exp.setLvalue(true);
        exp.type = exp.definition.getType();

        return null;
    }

    @Override
    public Void visit(IntLiteral exp, Type arg) {
        exp.type = IntType.getInstance();

        return null;
    }

    @Override
    public Void visit(CharLiteral exp, Type arg) {
        exp.type = CharType.getInstance();

        return null;
    }

    @Override
    public Void visit(DoubleLiteral exp, Type arg) {
        exp.type = DoubleType.getInstance();

        return null;
    }

    // Statements --------------------------------------------------------------
    @Override
    public Void visit(CompAssignment assignment, Type arg) {
        assignment.left.accept(this, null);
        assignment.right.accept(this, null);

        if (!assignment.left.getLvalue()) {
            new ErrorType(assignment.left.getLine(), assignment.left.getColumn(),
                    ("Expression " + assignment.left.getClass().getSimpleName() +
                            " cannot be on the left side of compound assignment"));
        }

        assignment.right.getType().compoundAssignableTo(assignment.left.getType(), assignment);

        return null;
    }

    @Override
    public Void visit(IfElse ifElse, Type returnType) {
        ifElse.condition.accept(this, null);
        ifElse.ifBody.forEach(stmt -> stmt.accept(this, returnType));
        if (!ifElse.elseBody.isEmpty())
            ifElse.elseBody.forEach(stmt -> stmt.accept(this, returnType));

        ifElse.condition.getType().mustBeCondition(ifElse.condition);

        return null;
    }

    @Override
    public Void visit(Read read, Type arg) {
        read.expression.accept(this, null);

        if (!read.expression.getLvalue()) {
            new ErrorType(read.expression.getLine(), read.expression.getColumn(),
                    ("Cannot read a value and insert it into expression " +
                            read.expression.getClass().getSimpleName()));
        }

        read.expression.getType().readable(read.expression);

        return null;
    }

    @Override
    public Void visit(Return returnStmt, Type returnType) {
        returnStmt.expression.accept(this, null);

        returnStmt.expression.getType().returns(returnType, returnStmt.expression);

        return null;
    }

    @Override
    public Void visit(While whileStmt, Type returnType) {
        whileStmt.condition.accept(this, null);
        whileStmt.body.forEach(stmt -> stmt.accept(this, returnType));

        whileStmt.condition.getType().mustBeCondition(whileStmt.condition);

        return null;
    }

    @Override
    public Void visit(Write write, Type arg) {
        write.expression.accept(this, null);

        write.expression.getType().writeable(write.expression);

        return null;
    }

    // Expressions and statement -----------------------------------------------
    @Override
    public Void visit(Assignment assignment, Type arg) {
        assignment.left.accept(this, null);
        assignment.right.accept(this, null);

        if (!assignment.left.getLvalue()) {
            new ErrorType(assignment.left.getLine(), assignment.left.getColumn(),
                    ("Expression " + assignment.left.getClass().getSimpleName() +
                            " cannot be on the left side of assignment"));
        }

        assignment.type = assignment.right.getType()
                .assignment(assignment.left.getType(), assignment);

        return null;
    }

    @Override
    public Void visit(FuncInvocation exp, Type arg) {
        exp.name.accept(this, null);
        exp.params.forEach(param -> param.accept(this, null));

        exp.type = exp.name.getType().parenthesis(exp.params, exp);

        return null;
    }

    @Override
    public Void visit(Increment exp, Type arg) {
        exp.expression.accept(this, null);

        if (!exp.expression.getLvalue()) {
            new ErrorType(exp.expression.getLine(), exp.expression.getColumn(),
                    ("Expression " + exp.expression.getClass().getSimpleName() +
                            " cannot perform increment/decrement operation"));
        }

        exp.type = exp.expression.getType().increment(exp);
        return null;
    }

}
