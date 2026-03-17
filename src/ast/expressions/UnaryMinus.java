package ast.expressions;

import semantic.Visitor;
import util.ArgumentsCheck;

public class UnaryMinus extends AbstractExpression {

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

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
