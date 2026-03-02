package ast.types;

import ast.expressions.Expression;
import util.ArgumentsCheck;

public class ArrayType implements Type {
    public Expression size;
    public Type of;

    public ArrayType(Type of, Expression size) {
        ArgumentsCheck.isNotNull(of);
        ArgumentsCheck.isNotNull(size);
        this.size = size;
        this.of = of;
    }

    @Override
    public String toString() {
        return of.getClass().getSimpleName()
                + " [ "
                + size.getClass().getSimpleName()
                + " ]";
    }
}
