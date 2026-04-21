package codegeneration;

import ast.definitions.VarDefinition;
import ast.expressions.Variable;

public class AddressCGVisitor extends AbstractCGVisitor {

    @Override
    public String visit(Variable variable, Void param) {
        String code = "";

        if (variable.definition.getScope() == 0) {
            code += "pusha " + ((VarDefinition) variable.definition).offset + "\n";
        } else {
            code += "pushi BP" + "\n"
                    + "pushi " + ((VarDefinition) variable.definition).offset + "\n"
                    + "addi" + "\n";
        }

        return code;
    }
}
