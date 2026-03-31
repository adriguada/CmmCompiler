package ast.types;

import ast.Locatable;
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
