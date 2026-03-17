package ast.types;

import semantic.Visitor;

public class DoubleType implements Type {

    @Override
    public String toString() {
        return "DoubleType";
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
