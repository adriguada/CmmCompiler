package ast.definitions;

import ast.AbstractLocatable;

public abstract class AbstractDef extends AbstractLocatable {

    public AbstractDef(int line, int column) {
        super(line, column);
    }
}