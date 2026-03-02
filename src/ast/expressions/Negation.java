package ast.expressions;

import ast.AbstractLocatable;
import util.ArgumentsCheck;

public class Negation extends AbstractLocatable implements Expression {

    public Expression expression;

    public Negation(int line, int column, Expression expression) {
        super(line, column);

        ArgumentsCheck.isNotNull(expression);

        this.expression = expression;
    }

    @Override
    public String toString() {
        return "!" + expression.getClass().getSimpleName();
    }
}
