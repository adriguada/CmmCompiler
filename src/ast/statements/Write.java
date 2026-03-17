package ast.statements;

import ast.AbstractLocatable;
import ast.expressions.Expression;
import semantic.Visitor;
import util.ArgumentsCheck;

public class Write extends AbstractLocatable implements Statement {
    public Expression expression;

    public Write(int line, int column, Expression expression) {
        super(line, column);

        ArgumentsCheck.isNotNull(expression);
        this.expression = expression;
    }

    @Override
    public String toString() {
        return "write " + expression.getClass().getSimpleName();
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
