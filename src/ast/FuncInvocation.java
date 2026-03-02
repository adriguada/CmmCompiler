package ast;

import ast.expressions.Expression;

import ast.expressions.Variable;
import ast.statements.Statement;
import util.ArgumentsCheck;

import java.util.ArrayList;
import java.util.List;

public class FuncInvocation extends AbstractLocatable implements Expression, Statement {

    public Variable name;
    public List<Expression> params = new ArrayList<>();

    public FuncInvocation(int line, int column, String name, List<Expression> params) {
        super(line, column);

        ArgumentsCheck.isNotNull(params);
        ArgumentsCheck.isNotNull(name);

        this.params.addAll(params);
        this.name = new Variable(line, column, name);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(name.name);
        sb.append("(");
        for (int i = 0; i < params.size()-1; i++) {
            sb.append(params.get(i).getClass().getSimpleName()).append(", ");
        }
        sb.append(params.getLast().getClass().getSimpleName());
        sb.append(")");

        return sb.toString();
    }
}
