package ast.expressions;

import ast.Locatable;
import ast.types.Type;

public interface Expression extends Locatable {
    boolean getLvalue();
    void setLvalue(boolean value);

    void setType(Type type);
    Type getType();
}
