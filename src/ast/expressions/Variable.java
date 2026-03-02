package ast.expressions;

import ast.AbstractLocatable;
import util.ArgumentsCheck;

public class Variable extends AbstractLocatable implements Expression {

    public String name;

    public Variable(int line, int column, String name) {
        super(line, column);

        ArgumentsCheck.isNotNull(name);

        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
