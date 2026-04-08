package codegeneration;

import ast.definitions.FuncDefinition;
import ast.definitions.VarDefinition;
import ast.types.FunctionType;
import ast.types.RecordField;
import ast.types.RecordType;
import semantic.AbstractVisitor;

import java.util.Collections;

public class OffsetVisitor extends AbstractVisitor<Void, Void> {

    private int globalOffset = 0;

    // Definitions
    @Override
    public Void visit(FuncDefinition funcDefinition, Void param) {
        funcDefinition.type.accept(this, null);
        funcDefinition.stmts.forEach(stmt -> stmt.accept(this, null));

        int acc = 0;
        for (VarDefinition vd : funcDefinition.vars) {
            vd.accept(this, null);

            acc += vd.type.numberOfBytes();
            vd.offset = -acc;
        }

        return null;
    }

    @Override
    public Void visit(VarDefinition varDefinition, Void param) {
        varDefinition.type.accept(this, null);

        if (varDefinition.scope == 0) {
            varDefinition.offset = globalOffset;
            globalOffset += varDefinition.type.numberOfBytes();
        }

        return null;
    }

    // Types
    @Override
    public Void visit(RecordType recordType, Void param) {
        int acc = 0;
        for (RecordField rf : recordType.fields) {
            rf.accept(this, null);

            rf.offset = acc;
            acc += rf.type.numberOfBytes();
        }

        return null;
    }

    @Override
    public Void visit(FunctionType functionType, Void param) {
        functionType.returnType.accept(this, null);

        int acc = 0;
        for (int i = functionType.params.size() - 1; i >= 0; i--) {
            VarDefinition vd = functionType.params.get(i);
            vd.accept(this, null);

            vd.offset = 4 + acc;
            acc += vd.type.numberOfBytes();
        }

        return null;
    }
}
