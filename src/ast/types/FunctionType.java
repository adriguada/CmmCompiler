package ast.types;

import ast.definitions.VarDefinition;
import semantic.Visitor;
import util.ArgumentsCheck;

import java.util.List;

public class FunctionType extends AbstractType {

    public Type returnType;
    public List<VarDefinition> params;

    public FunctionType(Type returnType, List<VarDefinition> params) {
        ArgumentsCheck.isNotNull(params);

        this.returnType = returnType;
        this.params = params;
    }

    @Override
    public String toString() {
        return "FunctionType (returnType: "
                + returnType.getClass().getSimpleName()
                + ", params: " + params.size() + ")";
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
