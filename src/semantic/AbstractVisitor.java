package semantic;

import ast.expStmt.Assignment;
import ast.expStmt.FuncInvocation;
import ast.Program;
import ast.definitions.FuncDefinition;
import ast.definitions.VarDefinition;
import ast.expStmt.Increment;
import ast.expressions.*;
import ast.statements.*;
import ast.types.*;

public abstract class AbstractVisitor<TP,TR> implements Visitor<TP,TR> {

    // Program -----------------------------------------------------------------
    @Override
    public TR visit(Program program, TP param) {
        program.definitions.forEach(def -> def.accept(this, param));
        return null;
    }


    // Definitions -------------------------------------------------------------
    @Override
    public TR visit(VarDefinition varDefinition, TP param) {
        varDefinition.type.accept(this, param);
        return null;
    }

    @Override
    public TR visit(FuncDefinition funcDefinition, TP param) {
        funcDefinition.type.accept(this, param);
        funcDefinition.vars.forEach(var -> var.accept(this, param));
        funcDefinition.stmts.forEach(stmt -> stmt.accept(this, param));
        return null;
    }


    // Expressions -------------------------------------------------------------
    @Override
    public TR visit(Arithmetic arithmetic, TP param) {
        arithmetic.left.accept(this, param);
        arithmetic.right.accept(this, param);
        return null;
    }

    @Override
    public TR visit(Cast cast, TP param) {
        cast.castType.accept(this, param);
        cast.casting.accept(this, param);
        return null;
    }

    @Override
    public TR visit(CharLiteral charLiteral, TP param) {
        return null;
    }

    @Override
    public TR visit(Comparison comparison, TP param) {
        comparison.left.accept(this, param);
        comparison.right.accept(this, param);
        return null;
    }

    @Override
    public TR visit(DoubleLiteral doubleLiteral, TP param) {
        return null;
    }

    @Override
    public TR visit(FieldAccess fieldAccess, TP param) {
        fieldAccess.accessing.accept(this, param);
        return null;
    }

    @Override
    public TR visit(Indexing indexing, TP param) {
        indexing.indexing.accept(this, param);
        indexing.index.accept(this, param);
        return null;
    }

    @Override
    public TR visit(IntLiteral intLiteral, TP param) {
        return null;
    }

    @Override
    public TR visit(Logical logical, TP param) {
        logical.left.accept(this, param);
        logical.right.accept(this, param);
        return null;
    }

    @Override
    public TR visit(Negation negation, TP param) {
        negation.expression.accept(this, param);
        return null;
    }

    @Override
    public TR visit(TernaryOp ternaryOp, TP param) {
        ternaryOp.condition.accept(this, param);
        ternaryOp.first.accept(this, param);
        ternaryOp.second.accept(this, param);
        return null;
    }

    @Override
    public TR visit(UnaryMinus unaryMinus, TP param) {
        unaryMinus.expression.accept(this, param);
        return null;
    }

    @Override
    public TR visit(Variable variable, TP param) {
        return null;
    }

    // Statements --------------------------------------------------------------
    @Override
    public TR visit(CompAssignment compAssignment, TP param) {
        compAssignment.left.accept(this, param);
        compAssignment.right.accept(this, param);
        return null;
    }

    @Override
    public TR visit(IfElse ifElse, TP param) {
        ifElse.condition.accept(this, param);
        ifElse.ifBody.forEach(stmt -> stmt.accept(this, param));
        ifElse.elseBody.forEach(stmt -> stmt.accept(this, param));
        return null;
    }

    @Override
    public TR visit(Read read, TP param) {
        read.expression.accept(this, param);
        return null;
    }

    @Override
    public TR visit(Return returnStmt, TP param) {
        returnStmt.expression.accept(this, param);
        return null;
    }

    @Override
    public TR visit(While whileStmt, TP param) {
        whileStmt.condition.accept(this, param);
        whileStmt.body.forEach(stmt -> stmt.accept(this, param));
        return null;
    }

    @Override
    public TR visit(Write write, TP param) {
        write.expression.accept(this, param);
        return null;
    }


    // Expression and Statement ------------------------------------------------
    @Override
    public TR visit(FuncInvocation funcInvocation, TP param) {
        funcInvocation.name.accept(this, param);
        funcInvocation.params.forEach(exp -> exp.accept(this, param));
        return null;
    }

    @Override
    public TR visit(Assignment assignment, TP param) {
        assignment.left.accept(this, param);
        assignment.right.accept(this, param);
        return null;
    }

    @Override
    public TR visit(Increment increment, TP param) {
        increment.expression.accept(this, param);
        return null;
    }

    // Types -------------------------------------------------------------------
    @Override
    public TR visit(ArrayType arrayType, TP param) {
        arrayType.of.accept(this, param);
        arrayType.size.accept(this, param);
        return null;
    }

    @Override
    public TR visit(CharType charType, TP param) {
        return null;
    }

    @Override
    public TR visit(DoubleType doubleType, TP param) {
        return null;
    }

    @Override
    public TR visit(ErrorType errorType, TP param) {
        return null;
    }

    @Override
    public TR visit(FunctionType functionType, TP param) {
        functionType.returnType.accept(this, param);
        functionType.params.forEach(var -> var.accept(this, param));
        return null;
    }

    @Override
    public TR visit(IntType intType, TP param) {
        return null;
    }

    @Override
    public TR visit(RecordType recordType, TP param) {
        recordType.fields.forEach(field -> field.accept(this, param));
        return null;
    }

    @Override
    public TR visit(RecordField field, TP param) {
        field.type.accept(this, param);
        return null;
    }

    @Override
    public TR visit(VoidType voidType, TP param) {
        return null;
    }

}
