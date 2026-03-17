package ast.expressions;

import ast.definitions.Definition;
import semantic.Visitor;
import util.ArgumentsCheck;

public class Variable extends AbstractExpression {

    public String name;
    public Definition definition;

    public Variable(int line, int column, String name) {
        super(line, column);

        ArgumentsCheck.isNotNull(name);

        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }

}
