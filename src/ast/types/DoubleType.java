package ast.types;

import semantic.Visitor;

public class DoubleType extends AbstractType {

    private static DoubleType instance;

    public static DoubleType getInstance() {
        if (instance == null) {
            instance = new DoubleType();
        }
        return instance;
    }

    @Override
    public String toString() {
        return "DoubleType";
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
