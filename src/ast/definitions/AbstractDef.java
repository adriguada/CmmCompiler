package ast.definitions;

import ast.AbstractLocatable;

public abstract class AbstractDef extends AbstractLocatable implements Definition {

    public String name;

    public AbstractDef(int line, int column, String name) {
        super(line, column);

        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }
}