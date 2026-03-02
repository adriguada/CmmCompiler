package ast.expressions;

import ast.AbstractLocatable;
import util.ArgumentsCheck;

public class FieldAccess extends AbstractLocatable implements Expression {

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
}
