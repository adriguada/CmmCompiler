package ast.expressions;

import semantic.Visitor;
import util.ArgumentsCheck;

public class CharLiteral extends AbstractExpression {

    public char value;

    public CharLiteral(int line, int column, char value) {
        super(line, column);

        ArgumentsCheck.isNotNull(value);

        this.value = value;
    }

    @Override
    public String toString() {
        return Character.toString(value);
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
