package ast.statements;

import ast.AbstractLocatable;
import ast.expressions.Expression;
import semantic.Visitor;
import util.ArgumentsCheck;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class IfElse extends AbstractLocatable implements Statement {

    public Expression condition;
    public List<Statement> ifBody = new ArrayList<>();
    public List<Statement> elseBody = new ArrayList<>();

    public IfElse(int line, int column, Expression condition, List<Statement> ifBody) {
        super(line, column);

        ArgumentsCheck.isNotNull(condition);
        ArgumentsCheck.isNotNull(ifBody);
        this.condition = condition;
        this.ifBody.addAll(ifBody);
    }

    public IfElse(int line, int column, Expression condition, List<Statement> ifBody, List<Statement> elseBody) {
        super(line, column);

        ArgumentsCheck.isNotNull(condition);
        ArgumentsCheck.isNotNull(ifBody);
        ArgumentsCheck.isNotNull(elseBody);
        this.condition = condition;
        this.ifBody = ifBody;
        this.elseBody = elseBody;
    }

    @Override
    public String toString() {
        return "if ( " + condition.getClass().getSimpleName() + " ) "
                + (Objects.isNull(elseBody)? "..." : "else ...");
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
