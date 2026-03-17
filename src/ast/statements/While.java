package ast.statements;

import ast.AbstractLocatable;
import ast.expressions.Expression;
import semantic.Visitor;
import util.ArgumentsCheck;

import java.util.List;

public class While extends AbstractLocatable implements Statement {

    public Expression condition;
    public List<Statement> body;

    public While(int line, int column, Expression condition, List<Statement> body) {
        super(line, column);

        ArgumentsCheck.isNotNull(condition);
        ArgumentsCheck.isNotNull(body);
        this.condition = condition;
        this.body = body;
    }

    @Override
    public String toString() {
        return "while ( " + condition.getClass().getSimpleName() + " ) ...";
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
