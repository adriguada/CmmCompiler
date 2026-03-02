package ast.definitions;

import ast.statements.Statement;
import ast.types.Type;

import java.util.List;

public class FuncDefinition extends AbstractDef implements Definition {

    public Type returnType;
    public List<VarDefinition> vars;
    public List<Statement> stmts;
    public List<VarDefinition> params;

    public FuncDefinition(int line, int column, Type returnType, String name,
                          List<VarDefinition> params, List<Statement> stmts, List<VarDefinition> vars) {
        super(line, column, name);

        this.returnType = returnType;
        this.vars = vars;
        this.stmts = stmts;
        this.params = params;
    }

    @Override
    public String toString() {
        return returnType.getClass().getSimpleName() + " "
                + super.name + " "
                + "( " + params.size() + " params )";
    }
}
