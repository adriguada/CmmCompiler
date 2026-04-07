package ast.definitions;

import ast.AbstractLocatable;
import ast.types.Type;

public abstract class AbstractDef extends AbstractLocatable implements Definition {

    public String name;
    public Type type;
    public int scope;

    public AbstractDef(int line, int column, String name, Type type) {
        super(line, column);

        this.type = type;
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Type getType() {
        return type;
    }

    @Override
    public int getScope() {
        return scope;
    }

    @Override
    public void setScope(int scope) {
        this.scope = scope;
    }
}