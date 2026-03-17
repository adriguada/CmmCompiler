package ast.statements;

import ast.AbstractLocatable;
import ast.expressions.Expression;
import semantic.Visitor;
import util.ArgumentsCheck;

public class Assignment extends AbstractLocatable implements Statement {

    public Expression left, right;

    public Assignment(int line, int column, Expression left, Expression right) {
        super(line, column);

        ArgumentsCheck.isNotNull(left);
        ArgumentsCheck.isNotNull(right);
        this.left = left;
        this.right = right;
    }

    @Override
    public String toString() {
        return left.getClass().getSimpleName()
                + " = "
                + right.getClass().getSimpleName();
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
