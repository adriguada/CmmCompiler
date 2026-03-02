package ast.definitions;

import ast.types.Type;
import util.ArgumentsCheck;

public class VarDefinition extends AbstractDef implements Definition {

    public Type type;

    public VarDefinition(int line, int column, Type type, String name) {
        super(line, column, name);

        ArgumentsCheck.isNotNull(type);
        this.type = type;
    }

    @Override
    public String toString() {
        return type.getClass().getSimpleName() + " " + name;
    }
}