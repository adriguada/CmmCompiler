package ast.types;

import semantic.Visitor;

public class VoidType extends AbstractType {

    public VoidType() {}

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return null;
    }

    @Override
    public boolean promotesTo(Type type) {
        return type instanceof VoidType;
    }

    @Override
    public int numberOfBytes() {
        return 0;
    }

    @Override
    public String toString() {
        return "void";
    }
}
