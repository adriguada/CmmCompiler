package ast.expressions;

import ast.AbstractLocatable;
import ast.types.Type;
import util.ArgumentsCheck;

public class Cast extends AbstractLocatable implements Expression {

    public Type type;
    public Expression casting;

    public Cast(int line, int column, Type type, Expression expression) {
        super(line, column);

        ArgumentsCheck.isNotNull(type);
        ArgumentsCheck.isNotNull(expression);

        this.type = type;
        this.casting = expression;
    }

    @Override
    public String toString() {
        return "(" + type + ")" + " " + casting.getClass().getSimpleName();
    }
}
