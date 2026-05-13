package ast.statements;

import ast.AbstractLocatable;
import ast.expressions.Expression;
import semantic.Visitor;
import util.ArgumentsCheck;

public class CompAssignment extends AbstractLocatable implements Statement {

    public Expression left, right;
    public String operator;

    public CompAssignment(int line, int column, Expression left, String op, Expression right) {
        super(line, column);

        ArgumentsCheck.isNotNull(left);
        ArgumentsCheck.isNotNull(right);
        ArgumentsCheck.isNotNull(op);

        this.left = left;
        this.operator = op;
        this.right = right;
    }

    @Override
    public String toString() {
        return left + " " + operator + "= " + right;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
