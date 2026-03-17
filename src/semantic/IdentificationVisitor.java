package semantic;

import ast.definitions.FuncDefinition;
import ast.definitions.VarDefinition;
import ast.expressions.Variable;
import ast.types.ErrorType;
import ast.types.RecordType;

public class IdentificationVisitor extends AbstractVisitor<Void, Void> {

    SymbolTable symbolTable = new SymbolTable();

    // Definitions
    @Override
    public Void visit(FuncDefinition f, Void arg) {
        if (!symbolTable.insert(f))
            new ErrorType(f.getLine(), f.getColumn(),
                    "Function '" + f.getName()
                            + "' is already defined in the current scope");

        symbolTable.set();

        f.type.accept(this, arg);
        f.vars.forEach(v -> v.accept(this, arg));
        f.stmts.forEach(stmt -> stmt.accept(this, arg));

        symbolTable.reset();

        return null;
    }

    @Override
    public Void visit(VarDefinition v, Void arg) {
        if (symbolTable.findInCurrentScope(v.name) != null)
            new ErrorType(v.getLine(), v.getColumn(),
                    "Variable '" + v.getName()
                            + "' is already defined in the current scope");
        else
            symbolTable.insert(v);

        v.type.accept(this, arg);

        return null;
    }

    // Expressions
    @Override
    public Void visit(Variable var, Void arg) {
        var.definition = symbolTable.find(var.name);

        if (var.definition == null)
            new ErrorType(var.getLine(), var.getColumn(),
                    "Variable '" + var.name + "' not defined");

        return null;
    }

    // Types
    public Void visit(RecordType record, Void arg) {
        symbolTable.set();
        record.fields.forEach(f -> f.type.accept(this, arg));
        symbolTable.reset();

        return null;
    }

}
