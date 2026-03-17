package ast.expressions;

import semantic.Visitor;
import util.ArgumentsCheck;

public class Comparison extends AbstractExpression {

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

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
