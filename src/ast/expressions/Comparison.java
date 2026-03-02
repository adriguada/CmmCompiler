package ast.expressions;

import ast.AbstractLocatable;
import util.ArgumentsCheck;

public class Comparison extends AbstractLocatable implements Expression {

    public String operator;
    public Expression left;
    public Expression right;

    public Comparison(int line, int column, Expression left, String operator, Expression right) {
        super(line, column);

        ArgumentsCheck.isNotNull(left);
        ArgumentsCheck.isNotNull(right);
        ArgumentsCheck.isNotNull(operator);

        this.left = left;
        this.operator = operator;
        this.right = right;
    }

    @Override
    public String toString() {
        return left.getClass().getSimpleName() + " "
                + operator + " "
                + right.getClass().getSimpleName();
    }
}
