package ast.expressions;

import ast.AbstractLocatable;
import util.ArgumentsCheck;

public class UnaryMinus extends AbstractLocatable implements Expression {

    public Expression expression;

    public UnaryMinus(int line, int column, Expression expression) {
        super(line, column);

        ArgumentsCheck.isNotNull(expression);

        this.expression = expression;
    }

    @Override
    public String toString() {
        return "-" + expression.getClass().getSimpleName();
    }
}
