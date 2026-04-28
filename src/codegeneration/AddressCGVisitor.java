package codegeneration;

import ast.definitions.VarDefinition;
import ast.expressions.FieldAccess;
import ast.expressions.Indexing;
import ast.expressions.Variable;
import ast.types.IntType;
import ast.types.RecordType;

public class AddressCGVisitor extends AbstractCGVisitor<Void, Void> {

    private CodeGenerator cg;
    private ValueCGVisitor valueCGVisitor;

    private static AddressCGVisitor instance;

    public static AddressCGVisitor getInstance() {
        if (instance == null)
            instance = new AddressCGVisitor();
        return instance;
    }

    public void setValueCGVisitor(ValueCGVisitor valueCGVisitor) {
        this.valueCGVisitor = valueCGVisitor;
    }

    public void setCg(CodeGenerator cg) {
        this.cg = cg;
    }

    @Override
    public Void visit(Variable variable, Void param) {
        if (variable.definition.getScope() == 0) {
            cg.pusha(((VarDefinition) variable.definition).offset);
        } else {
            cg.pushBP();
            cg.pushi(((VarDefinition) variable.definition).offset);
            cg.add(IntType.getInstance());
        }

        return null;
    }

    @Override
    public Void visit(Indexing ast, Void param) {
        ast.indexing.accept(this, null);

        cg.pushi(ast.getType().numberOfBytes());

        ast.index.accept(valueCGVisitor, null);
        cg.convertTo(ast.index.getType(), IntType.getInstance());

        cg.mul(IntType.getInstance());

        cg.add(IntType.getInstance());

        return null;
    }

    @Override
    public Void visit(FieldAccess ast, Void param) {
        ast.accessing.accept(this, null);

        cg.pushi(((RecordType) ast.accessing.getType()).getField(ast.field).offset);

        cg.add(IntType.getInstance());

        return null;
    }
}
