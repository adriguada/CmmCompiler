package ast;

import ast.definitions.Definition;
import semantic.Visitor;
import util.ArgumentsCheck;

import java.util.ArrayList;
import java.util.List;

public class Program implements ASTNode {
    public List<Definition> definitions = new ArrayList<>();

    public Program(Definition main, List<Definition> definitions) {

        ArgumentsCheck.isNotNull(main);
        ArgumentsCheck.isNotNull(definitions);

        definitions.add(main);
        this.definitions.addAll(definitions);
    }

    @Override
    public String toString() {
        return "Program: " + definitions.size() + " definition(s)";
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}