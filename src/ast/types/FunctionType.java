package ast.types;

import ast.expStmt.FuncInvocation;
import ast.definitions.VarDefinition;
import ast.expressions.Expression;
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
    public Type parenthesis(List<Expression> params, FuncInvocation ast) {
        if (params.size() != this.params.size())
            return new ErrorType(ast.getLine(), ast.getColumn(),
                    "Function expected " + this.params.size()
                            + " parameters, but found " + params.size());

        if (!(returnType.isBuiltIn() || (returnType instanceof VoidType)))
            return new ErrorType(ast.getLine(), ast.getColumn(),
                    "Function return type must be built-in");

        for (int i=0; i < params.size(); i++) {
            if (!(params.get(i).getType().isBuiltIn()
                    && params.get(i).getType().promotesTo(this.params.get(i).getType())))
                return new ErrorType(ast.getLine(), ast.getColumn(),
                        "Parameter not expected in function");
        }

        return returnType;
    }

    @Override
    public int numberOfBytes() {
        throw new UnsupportedOperationException("Function types do not have a memory size.");
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }

    @Override
    public String toString() {
        return "FunctionType (returnType: "
                + returnType.getClass().getSimpleName()
                + ", params: " + params.size() + ")";
    }
}
