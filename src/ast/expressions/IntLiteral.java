package ast.expressions;

import ast.AbstractLocatable;

public class IntLiteral extends AbstractLocatable implements Expression {

    public int value;

    public IntLiteral(int line, int column, int value) {
        super(line, column);

        this.value = value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
