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
        StringBuilder sb = new StringBuilder();

        Type returnType = ((FunctionType) type).returnType;
        if (returnType != null)
            sb.append(returnType.toString());
        else
            sb.append("void");

        sb.append(" ").append(name).append("(");

        for (int i = 0; i < ((FunctionType) type).params.size()-1; i++)
            sb.append(((FunctionType) type).params.get(i)).append(", ");
        if (!((FunctionType) type).params.isEmpty())
            sb.append(((FunctionType) type).params.getLast());

        sb.append(") ");

        sb.append("{\n");
        for (VarDefinition var : vars)
            sb.append("\t").append(var).append("\n");

        sb.append("\n");

        for (Statement stmt : stmts)
            sb.append("\t").append(stmt).append("\n");

        sb.append("}");

        return sb.toString();
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
