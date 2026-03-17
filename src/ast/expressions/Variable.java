package ast.expressions;

import semantic.Visitor;
import util.ArgumentsCheck;

public class Variable extends AbstractExpression {

    public String name;

    public Variable(int line, int column, String name) {
        super(line, column);

        ArgumentsCheck.isNotNull(name);

        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }

}
