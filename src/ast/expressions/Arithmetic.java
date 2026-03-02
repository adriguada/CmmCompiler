package ast.expressions;

import ast.AbstractLocatable;
import util.ArgumentsCheck;

public class Arithmetic extends AbstractLocatable implements Expression {

    public String operator;
    public Expression left;
    public Expression right;

    public Arithmetic(int line, int column, Expression left, String operator, Expression right) {
        super(line, column);

        ArgumentsCheck.isNotNull(left);
        ArgumentsCheck.isNotNull(operator);
        ArgumentsCheck.isNotNull(right);

        this.operator = operator;
        this.left = left;
        this.right = right;
    }

    @Override
    public String toString() {
        return left.getClass().getSimpleName() + " "
                + operator + " "
                + right.getClass().getSimpleName();
    }
}
