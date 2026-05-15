package ast.expressions;

import semantic.Visitor;
import util.ArgumentsCheck;

public class TernaryOp extends AbstractExpression {

    public Expression condition, first, second;

    public TernaryOp(int line, int column, Expression condition, Expression first, Expression second) {
        super(line, column);

        ArgumentsCheck.isNotNull(condition);
        ArgumentsCheck.isNotNull(first);
        ArgumentsCheck.isNotNull(second);

        this.condition = condition;
        this.first = first;
        this.second = second;
    }

    @Override
    public String toString() {
        return condition + " ? " + first + " : " + second;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
