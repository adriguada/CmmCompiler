package ast.types;

import ast.expressions.Expression;
import ast.expressions.Indexing;
import ast.expressions.IntLiteral;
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
    public Type squareBrackets(Type type, Indexing ast) {
        if (type instanceof ErrorType)
            return type;

        if (type.promotesTo(IntType.getInstance()))
            return of;

        return new ErrorType(ast.getLine(), ast.getColumn(),
                "Not supported indexing operation for types " + this + " and " + type);
    }

    @Override
    public int numberOfBytes() {
        return of.numberOfBytes() * ((IntLiteral) size).value;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }

    @Override
    public String toString() {
        return of.getClass().getSimpleName()
                + " [ "
                + size
                + " ]";
    }
}