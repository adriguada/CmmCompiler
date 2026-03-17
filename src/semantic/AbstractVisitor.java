package semantic;

import ast.FuncInvocation;
import ast.Program;
import ast.definitions.FuncDefinition;
import ast.definitions.VarDefinition;
import ast.expressions.*;
import ast.statements.*;
import ast.types.*;

public abstract class AbstractVisitor<TR,TP> implements Visitor<TR,TP> {

    // Program -----------------------------------------------------------------
    @Override
    public TP visit(Program program, TR param) {
        program.definitions.forEach(def -> def.accept(this, param));
        return null;
    }


    // Definitions -------------------------------------------------------------
    @Override
    public TP visit(VarDefinition varDefinition, TR param) {
        varDefinition.type.accept(this, param);
        return null;
    }

    @Override
    public TP visit(FuncDefinition funcDefinition, TR param) {
        funcDefinition.type.accept(this, param);
        funcDefinition.vars.forEach(var -> var.accept(this, param));
        funcDefinition.stmts.forEach(stmt -> stmt.accept(this, param));
        return null;
    }


    // Expressions -------------------------------------------------------------
    @Override
    public TP visit(Arithmetic arithmetic, TR param) {
        arithmetic.left.accept(this, param);
        arithmetic.right.accept(this, param);
        return null;
    }

    @Override
    public TP visit(Cast cast, TR param) {
        cast.castType.accept(this, param);
        cast.casting.accept(this, param);
        return null;
    }

    @Override
    public TP visit(CharLiteral charLiteral, TR param) {
        return null;
    }

    @Override
    public TP visit(Comparison comparison, TR param) {
        comparison.left.accept(this, param);
        comparison.right.accept(this, param);
        return null;
    }

    @Override
    public TP visit(DoubleLiteral doubleLiteral, TR param) {
        return null;
    }

    @Override
    public TP visit(FieldAccess fieldAccess, TR param) {
        fieldAccess.accessing.accept(this, param);
        return null;
    }

    @Override
    public TP visit(Indexing indexing, TR param) {
        indexing.indexing.accept(this, param);
        indexing.index.accept(this, param);
        return null;
    }

    @Override
    public TP visit(IntLiteral intLiteral, TR param) {
        return null;
    }

    @Override
    public TP visit(Logical logical, TR param) {
        logical.left.accept(this, param);
        logical.right.accept(this, param);
        return null;
    }

    @Override
    public TP visit(Negation negation, TR param) {
        negation.expression.accept(this, param);
        return null;
    }

    @Override
    public TP visit(UnaryMinus unaryMinus, TR param) {
        unaryMinus.expression.accept(this, param);
        return null;
    }

    @Override
    public TP visit(Variable variable, TR param) {
        return null;
    }

    // Statements --------------------------------------------------------------
    @Override
    public TP visit(Assignment assignment, TR param) {
        assignment.left.accept(this, param);
        assignment.right.accept(this, param);
        return null;
    }

    @Override
    public TP visit(IfElse ifElse, TR param) {
        ifElse.condition.accept(this, param);
        ifElse.ifBody.forEach(stmt -> stmt.accept(this, param));
        ifElse.elseBody.forEach(stmt -> stmt.accept(this, param));
        return null;
    }

    @Override
    public TP visit(Read read, TR param) {
        read.expression.accept(this, param);
        return null;
    }

    @Override
    public TP visit(Return returnStmt, TR param) {
        returnStmt.expression.accept(this, param);
        return null;
    }

    @Override
    public TP visit(While whileStmt, TR param) {
        whileStmt.condition.accept(this, param);
        whileStmt.body.forEach(stmt -> stmt.accept(this, param));
        return null;
    }

    @Override
    public TP visit(Write write, TR param) {
        write.expression.accept(this, param);
        return null;
    }


    // Expression and Statement ------------------------------------------------
    @Override
    public TP visit(FuncInvocation funcInvocation, TR param) {
        funcInvocation.name.accept(this, param);
        funcInvocation.params.forEach(exp -> exp.accept(this, param));
        return null;
    }


    // Types -------------------------------------------------------------------
    @Override
    public TP visit(ArrayType arrayType, TR param) {
        arrayType.of.accept(this, param);
        arrayType.size.accept(this, param);
        return null;
    }

    @Override
    public TP visit(CharType charType, TR param) {
        return null;
    }

    @Override
    public TP visit(DoubleType doubleType, TR param) {
        return null;
    }

    @Override
    public TP visit(FunctionType functionType, TR param) {
        functionType.returnType.accept(this, param);
        functionType.params.forEach(var -> var.accept(this, param));
        return null;
    }

    @Override
    public TP visit(IntType intType, TR param) {
        return null;
    }

    @Override
    public TP visit(RecordType recordType, TR param) {
        recordType.fields.forEach(field -> field.accept(this, param));
        return null;
    }

    @Override
    public TP visit(RecordField field, TR param) {
        field.type.accept(this, param);
        return null;
    }
}
