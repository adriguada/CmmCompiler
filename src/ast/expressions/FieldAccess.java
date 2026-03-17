package ast.expressions;

import semantic.Visitor;
import util.ArgumentsCheck;

public class FieldAccess extends AbstractExpression {

    public String field;
    public Expression accessing;

    public FieldAccess(int line, int column, Expression accessing, String field) {
        super(line, column);

        ArgumentsCheck.isNotNull(field);
        ArgumentsCheck.isNotNull(accessing);

        this.field = field;
        this.accessing = accessing;
    }

    @Override
    public String toString() {
        return accessing.getClass().getSimpleName() + " "
                + "." + " "
                + field;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
