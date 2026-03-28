package ast.types;

import semantic.Visitor;

public class CharType extends AbstractType {

    private static CharType instance;

    public static CharType getInstance() {
        if (instance == null) {
            instance = new CharType();
        }
        return instance;
    }

    @Override
    public String toString() {
        return "CharType";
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
