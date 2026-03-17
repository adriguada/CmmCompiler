package semantic;

import ast.expressions.FieldAccess;
import ast.expressions.Indexing;
import ast.expressions.Variable;
import ast.statements.Assignment;
import ast.statements.Read;
import ast.types.ErrorType;

public class TypeCheckingVisitor extends AbstractVisitor<Void, Void> {

    @Override
    public Void visit(Assignment assignment, Void param) {
        assignment.left.accept(this, null);
        assignment.right.accept(this, null);

        if (!assignment.left.getLvalue()) {
            new ErrorType(assignment.left.getLine(), assignment.left.getColumn(),
                    ("Expression " +
                            assignment.left.getClass().getSimpleName() +
                            " cannot be on the left side of assignment"));
        }

        return null;
    }

    @Override
    public Void visit(Read read, Void param) {
        read.expression.accept(this, null);

        if (!read.expression.getLvalue()) {
            new ErrorType(read.expression.getLine(), read.expression.getColumn(),
                    ("Cannot read a value and insert it into expression " +
                            read.expression.getClass().getSimpleName()));
        }

        return null;
    }

    @Override
    public Void visit(Variable variable, Void param) {
        variable.setLvalue(true);

        return null;
    }

    @Override
    public Void visit(Indexing indexing, Void param) {
        indexing.indexing.accept(this, null);
        indexing.index.accept(this, null);

        indexing.setLvalue(true);

        return null;
    }

    @Override
    public Void visit(FieldAccess fieldAccess, Void param) {
        fieldAccess.accessing.accept(this, null);

        fieldAccess.setLvalue(true);

        return null;
    }
}
