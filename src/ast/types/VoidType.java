package ast.types;

import semantic.Visitor;

public class VoidType implements Type {

    public VoidType() {}

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return null;
    }

    @Override
    public String toString() {
        return "void";
    }
}
