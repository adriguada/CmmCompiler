package ast.definitions;

import ast.statements.Statement;
import ast.types.FunctionType;
import ast.types.Type;
import semantic.Visitor;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class FuncDefinition extends AbstractDef implements Definition {

    public List<VarDefinition> vars = new ArrayList<>();
    public List<Statement> stmts = new ArrayList<>();

    public FuncDefinition(int line, int column, Type returnType, String name,
                          List<VarDefinition> params, List<Statement> stmts, List<VarDefinition> vars) {
        super(line, column, name, new FunctionType(returnType, params));

        this.stmts.addAll(stmts);
        this.vars.addAll(vars);
    }

    @Override
    public String toString() {
        return (Objects.isNull(type))? "void" : ((FunctionType) type).returnType.getClass().getSimpleName() + " "
                + name + " "
                + "( " + vars.size() + " vars )";
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
