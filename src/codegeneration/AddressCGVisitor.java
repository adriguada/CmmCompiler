package codegeneration;

import ast.definitions.VarDefinition;
import ast.expressions.Variable;
import ast.types.IntType;
import util.ArgumentsCheck;

public class AddressCGVisitor extends AbstractCGVisitor {

    private final CodeGenerator cg;

    public AddressCGVisitor(CodeGenerator cg) {
        ArgumentsCheck.isNotNull(cg);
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
}
