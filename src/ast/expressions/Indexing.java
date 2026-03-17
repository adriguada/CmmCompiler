package ast.expressions;

import semantic.Visitor;
import util.ArgumentsCheck;

public class Indexing extends AbstractExpression {

    public Expression indexing, index;

    public Indexing(int line, int column, Expression indexing, Expression index) {
        super(line, column);

        ArgumentsCheck.isNotNull(indexing);
        ArgumentsCheck.isNotNull(index);

        this.indexing = indexing;
        this.index = index;
    }

    @Override
    public String toString() {
        return indexing.getClass().getSimpleName() + " "
                + "[" + " "
                + index.getClass().getSimpleName() + " "
                + "]";
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
