package ast.definitions;

import ast.types.Type;

public class VarDefinition extends AbstractDef implements Definition {

    public VarDefinition(int line, int column, Type type, String name) {
        super(line, column, name, type);
    }

    @Override
    public String toString() {
        return type.getClass().getSimpleName() + " " + name;
    }
}