package ast.definitions;

import ast.types.Type;
import semantic.Visitor;

public class VarDefinition extends AbstractDef implements Definition {

    public int offset;

    public VarDefinition(int line, int column, Type type, String name) {
        super(line, column, name, type);
    }

    public VarDefinition(int line, int column, String name, Type type) {
        super(line, column, name, type);
    }

    @Override
    public String toString() {
        return type.getClass().getSimpleName() + " " + name;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}