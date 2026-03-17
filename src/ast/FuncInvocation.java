package ast;

import ast.expressions.AbstractExpression;
import ast.expressions.Expression;

import ast.expressions.Variable;
import ast.statements.Statement;
import semantic.Visitor;
import util.ArgumentsCheck;

import java.util.ArrayList;
import java.util.List;

public class FuncInvocation extends AbstractExpression
        implements Expression, Statement {

    public Variable name;
    public List<Expression> params = new ArrayList<>();
    public boolean lvalue;

    public FuncInvocation(int line, int column, String name, List<Expression> params) {
        super(line, column);

        ArgumentsCheck.isNotNull(params);
        ArgumentsCheck.isNotNull(name);

        this.params.addAll(params);
        this.name = new Variable(line, column, name);

        this.lvalue = false;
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

    @Override
    public boolean getLvalue() {
        return lvalue;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
