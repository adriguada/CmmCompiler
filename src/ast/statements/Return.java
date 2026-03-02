package ast.statements;

import ast.AbstractLocatable;
import ast.expressions.Expression;

public class Return extends AbstractLocatable implements Statement {

    public Expression expression;

    public Return(int line, int column, Expression expression) {
        super(line, column);

        this.expression = expression;
    }

    @Override
    public String toString() {
        return "return " + expression.getClass().getSimpleName();
    }
}
