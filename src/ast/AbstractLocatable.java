package ast;

public abstract class AbstractLocatable implements Locatable {

    private final int line, column;

    public AbstractLocatable(int line, int column) {
        this.line = line;
        this.column = column;
    }

    public int getLine() {
        return line;
    }

    public int getColumn() {
        return column;
    }
}