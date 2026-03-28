package ast.types;

import semantic.Visitor;

public class IntType extends AbstractType {

    private static IntType instance;

    public static IntType getInstance() {
        if (instance == null) {
            instance = new IntType();
        }
        return instance;
    }

    @Override
    public String toString() {
        return "IntType";
    }

    @Override
    public boolean isBuiltIn() {
        return true;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
