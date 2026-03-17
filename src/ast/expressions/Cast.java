package ast.expressions;

import ast.types.Type;
import semantic.Visitor;
import util.ArgumentsCheck;

public class Cast extends AbstractExpression {

    public Type castType;
    public Expression casting;

    public Cast(int line, int column, Type type, Expression expression) {
        super(line, column);

        ArgumentsCheck.isNotNull(type);
        ArgumentsCheck.isNotNull(expression);

        this.castType = type;
        this.casting = expression;
    }

    @Override
    public String toString() {
        return "(" + castType + ")" + " " + casting.getClass().getSimpleName();
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
