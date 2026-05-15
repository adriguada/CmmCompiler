package ast.expStmt;

import ast.expressions.AbstractExpression;
import ast.expressions.Expression;
import ast.statements.Statement;
import semantic.Visitor;
import util.ArgumentsCheck;

public class Assignment extends AbstractExpression implements Statement {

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
        return left + " = " + right;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
