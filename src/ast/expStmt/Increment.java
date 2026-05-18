package ast.expStmt;

import ast.expressions.AbstractExpression;
import ast.expressions.Expression;
import ast.statements.Statement;
import semantic.Visitor;
import util.ArgumentsCheck;

public class Increment extends AbstractExpression implements Statement {

    public Expression expression;
    public String leftOp, rightOp;

    public Increment(int line, int column, String leftOp, Expression expression, String rightOp) {
        super(line, column);

        ArgumentsCheck.isNotNull(expression);

        this.expression = expression;
        this.leftOp = leftOp;
        this.rightOp = rightOp;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
