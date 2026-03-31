package ast.types;

import ast.expressions.Expression;
import semantic.Visitor;
import util.ArgumentsCheck;

public class ArrayType extends AbstractType {
    public Expression size;
    public Type of;

    public ArrayType(Type of, Expression size) {
        ArgumentsCheck.isNotNull(of);

        this.size = size;
        this.of = of;
    }

    public static ArrayType create(Type of, Expression size) {

        // TODO esto funciona para vectores de 2 dimensiones, pero no para vectores de más de 2

        if (of instanceof ArrayType) {
            Expression sizeExpr = ((ArrayType) of).size;
            ((ArrayType) of).size = size;
            return new ArrayType(of, sizeExpr);

        }

        return new ArrayType(of, size);
    }

    @Override
    public String toString() {
        return of.getClass().getSimpleName()
                + " [ "
                + size
                + " ]";
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}