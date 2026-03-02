package ast.expressions;

import ast.AbstractLocatable;
import util.ArgumentsCheck;

public class Logical extends AbstractLocatable implements Expression {

    public Expression left;
    public Expression right;
    public String operator;

    public Logical(int line, int column, Expression left, String operator, Expression right) {
        super(line, column);

        ArgumentsCheck.isNotNull(left);
        ArgumentsCheck.isNotNull(right);
        ArgumentsCheck.isNotNull(operator);

        this.left = left;
        this.right = right;
        this.operator = operator;
    }

    @Override
    public String toString() {
        return left.getClass().getSimpleName() + " "
                + operator + " "
                + right.getClass().getSimpleName();
    }
}
