package ast.expressions;

import ast.AbstractLocatable;
import util.ArgumentsCheck;

public class CharLiteral extends AbstractLocatable implements Expression {

    public char value;

    public CharLiteral(int line, int column, char value) {
        super(line, column);

        ArgumentsCheck.isNotNull(value);

        this.value = value;
    }

    @Override
    public String toString() {
        return Character.toString(value);
    }
}
