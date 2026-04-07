package ast.types;

import ast.AbstractLocatable;
import semantic.Visitor;
import util.ArgumentsCheck;

public class RecordField extends AbstractLocatable {

    public String name;
    public Type type;
    public int offset;

    public RecordField(int line, int column, Type type, String name) {
        super(line, column);

        ArgumentsCheck.isNotNull(type);
        ArgumentsCheck.isNotNull(name);

        this.name = name;
        this.type = type;
    }

    @Override
    public String toString() {
        return name + ":" + " " + type.getClass().getSimpleName();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof RecordField)
            return name.equals(((RecordField) obj).name);
        return false;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
