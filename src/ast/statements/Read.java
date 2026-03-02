package ast.statements;

import ast.AbstractLocatable;
import ast.expressions.Expression;
import util.ArgumentsCheck;

public class Read extends AbstractLocatable implements Statement {

    public Expression expression;

    public Read(int line, int column, Expression expression) {
        super(line, column);

        ArgumentsCheck.isNotNull(expression);
        this.expression = expression;
    }

    @Override
    public String toString() {
        return "read " + expression.getClass().getSimpleName();
    }
}
