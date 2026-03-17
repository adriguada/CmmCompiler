package ast.types;

import ast.AbstractLocatable;
import errorhandler.ErrorHandler;
import semantic.Visitor;
import util.ArgumentsCheck;

public class ErrorType extends AbstractLocatable implements Type {

    public String message;

    public ErrorType(int line, int column, String message) {
        super(line, column);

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
}
