package ast.expressions;

import ast.AbstractLocatable;

public class DoubleLiteral extends AbstractLocatable implements Expression {

    public double value;

    public DoubleLiteral(int line, int column, double value) {
        super(line, column);
        this.value = value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
