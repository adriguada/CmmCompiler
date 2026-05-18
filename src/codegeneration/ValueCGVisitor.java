package codegeneration;

import ast.expStmt.Assignment;
import ast.expStmt.FuncInvocation;
import ast.definitions.VarDefinition;
import ast.expStmt.Increment;
import ast.expressions.*;
import ast.types.FunctionType;
import ast.types.IntType;
import ast.types.Type;

import java.util.List;

public class ValueCGVisitor extends AbstractCGVisitor<Void, Void> {

    private CodeGenerator cg;
    private AddressCGVisitor addressCGVisitor;

    private static ValueCGVisitor instance;

    public static ValueCGVisitor getInstance() {
        if (instance == null) {
            instance = new ValueCGVisitor();
        }
        return instance;
    }

    public void setCg(CodeGenerator cg) {
        this.cg = cg;
    }

    public void setAddressCGVisitor(AddressCGVisitor addressCGVisitor) {
        this.addressCGVisitor = addressCGVisitor;
    }

    @Override
    public Void visit(Arithmetic exp, Void param) {
        exp.left.accept(this, null);
        cg.convertTo(exp.left.getType(), exp.getType());

        exp.right.accept(this, null);
        cg.convertTo(exp.right.getType(), exp.getType());

        cg.arithmetic(exp.operator, exp.getType());

        return null;
    }

    @Override
    public Void visit(Assignment exp, Void param) {
        exp.left.accept(addressCGVisitor, null);
        exp.right.accept(this, null);

        cg.convertTo(exp.right.getType(), exp.left.getType());

        cg.store(exp.left.getType());

        exp.right.accept(this, null);
        cg.convertTo(exp.right.getType(), exp.left.getType());

        return null;
    }

    @Override
    public Void visit(Cast exp, Void param) {
        exp.casting.accept(this, null);
        cg.convertTo(exp.casting.getType(), exp.castType);

        return null;
    }

    @Override
    public Void visit(CharLiteral exp, Void param) {
        cg.pushb(exp.value);

        return null;
    }

    @Override
    public Void visit(Comparison exp, Void param) {
        Type superType = exp.getType()
                .superType(exp.left.getType())
                .superType(exp.right.getType());

        exp.left.accept(this, null);
        cg.convertTo(exp.left.getType(), superType);

        exp.right.accept(this, null);
        cg.convertTo(exp.right.getType(), superType);

        cg.comparison(exp.operator, superType);

        return null;
    }

    @Override
    public Void visit(DoubleLiteral exp, Void param) {
        cg.pushf(exp.value);

        return null;
    }

    @Override
    public Void visit(FieldAccess exp, Void param) {
        exp.accept(addressCGVisitor, null);
        cg.load(exp.getType());

        return null;
    }

    @Override
    public Void visit(FuncInvocation exp, Void param) {
        List<VarDefinition> funcParams = ((FunctionType) exp.name.type).params;

        for (int i = 0; i < funcParams.size(); i++) {
            exp.params.get(i).accept(this, null);
            cg.convertTo(exp.params.get(i).getType(), funcParams.get(i).getType());
        }

        cg.call(exp.name.name);

        return null;
    }

    @Override
    public Void visit(Increment exp, Void param) {
        if (exp.leftOp != null) { // ++i
            // increment and then push i
            exp.expression.accept(addressCGVisitor, null);

            exp.expression.accept(this, null);
            cg.increment(exp.leftOp, exp.expression.getType());

            cg.store(exp.expression.getType());
            exp.expression.accept(this, null);

        } else { // i++
            // push i and then increment
            exp.expression.accept(this, null);

            exp.expression.accept(addressCGVisitor, null);

            exp.expression.accept(this, null);
            cg.increment(exp.rightOp, exp.expression.getType());

            cg.store(exp.expression.getType());
        }
        return null;
    }

    @Override
    public Void visit(Indexing exp, Void param) {
        exp.accept(addressCGVisitor, null);
        cg.load(exp.getType());

        return null;
    }

    @Override
    public Void visit(IntLiteral exp, Void param) {
        cg.pushi(exp.value);

        return null;
    }

    @Override
    public Void visit(Logical exp, Void param) {
        exp.left.accept(this, null);
        cg.convertTo(exp.left.getType(), IntType.getInstance());

        exp.right.accept(this, null);
        cg.convertTo(exp.right.getType(), IntType.getInstance());

        cg.logical(exp.operator);

        return null;
    }

    @Override
    public Void visit(Negation exp, Void param) {
        exp.expression.accept(this, null);
        cg.convertTo(exp.expression.getType(), IntType.getInstance());

        cg.not();

        return null;
    }

    @Override
    public Void visit(TernaryOp exp, Void param) {
        String secondOpt = cg.nextLabel();
        String exit = cg.nextLabel();

        exp.condition.accept(this, null);
        cg.jz(secondOpt);

        exp.first.accept(this, null);
        cg.convertTo(exp.first.getType(), exp.getType());
        cg.jmp(exit);

        cg.label(secondOpt);
        exp.second.accept(this, null);
        cg.convertTo(exp.second.getType(), exp.getType());

        cg.label(exit);

        return null;
    }

    @Override
    public Void visit(UnaryMinus exp, Void param) {
        exp.expression.accept(this, null);
        cg.convertTo(exp.expression.getType(), exp.getType());

        cg.pushi(-1);
        cg.convertTo(IntType.getInstance(), exp.getType());

        cg.mul(exp.getType());

        return null;
    }

    @Override
    public Void visit(Variable exp, Void param) {
        exp.accept(addressCGVisitor, null);
        cg.load(exp.getType());

        return null;
    }

}
