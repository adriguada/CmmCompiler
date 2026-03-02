package ast.expressions;

import ast.AbstractLocatable;
import util.ArgumentsCheck;

public class Indexing extends AbstractLocatable implements Expression {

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
}
