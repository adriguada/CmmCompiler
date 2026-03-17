package ast.expressions;


import semantic.Visitor;

public class IntLiteral extends AbstractExpression {

    public int value;

    public IntLiteral(int line, int column, int value) {
        super(line, column);

        this.value = value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
