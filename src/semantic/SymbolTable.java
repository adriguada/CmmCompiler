package semantic;

import ast.definitions.Definition;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SymbolTable {
    private int scope;
    private List<Map<String,Definition>> table;

    public SymbolTable() {
        this.scope = 0;
        this.table = new ArrayList<>();
        this.table.add(new HashMap<>());
    }

    public void set() {
        table.add(new HashMap<>());
        scope++;
    }

    public void reset() {
        table.removeLast();
        scope--;
    }

    public boolean insert(Definition definition) {
        if (findInCurrentScope(definition.getName()) != null)
            return false;

        definition.setScope(scope);
        table.get(scope).put(definition.getName(), definition);

        return true;
    }

    public Definition find(String id) {
        Definition searching = null;
        for (Map<String,Definition> scopeSt : table) {
            if (scopeSt.containsKey(id)) {
                searching = scopeSt.get(id);
                break;
            }
        }

        return searching;
    }

    public Definition findInCurrentScope(String id) {
        return table.get(scope).get(id);
    }
}
