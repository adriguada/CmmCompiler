package ast.types;

import ast.Locatable;
import ast.expressions.Expression;
import ast.statements.Statement;
import errorhandler.ErrorHandler;
import semantic.Visitor;
import util.ArgumentsCheck;

public class ErrorType extends AbstractType implements Locatable {

    public String message;
    private int line, column;

    public ErrorType(int line, int column, String message) {
        this.line = line;
        this.column = column;

        ArgumentsCheck.isNotNull(message);
        this.message = message;

        ErrorHandler.getInstance().addError(this);
    }

    @Override
    public Type assignment(Type type, Statement statement) { return null; }

    @Override
    public void readable(Expression expression) {}

    @Override
    public void writeable(Expression expression) {}

    @Override
    public void mustBeCondition(Expression expression) {}

    @Override
    public void returns(Type type, Expression expression) {}

    @Override
    public int numberOfBytes() {
        return 0;
    }


    @Override
    public String toString() {
        return "ERROR (" + line + ", " + column + "): " + message;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }

    @Override
    public int getLine() {
        return line;
    }

    @Override
    public int getColumn() {
        return column;
    }
}
