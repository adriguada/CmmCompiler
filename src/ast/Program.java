package ast;

import ast.definitions.Definition;
import util.ArgumentsCheck;

import java.util.ArrayList;
import java.util.List;

public class Program implements ASTNode {
    public List<Definition> definitions = new ArrayList<Definition>();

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
}