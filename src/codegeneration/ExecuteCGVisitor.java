package codegeneration;

import ast.Program;
import ast.definitions.Definition;
import ast.definitions.FuncDefinition;
import ast.definitions.VarDefinition;
import ast.statements.Assignment;
import ast.statements.Read;
import ast.statements.Statement;
import ast.statements.Write;
import ast.types.FunctionType;

public class ExecuteCGVisitor extends AbstractCGVisitor {

    AddressCGVisitor addressCGVisitor = new AddressCGVisitor();
    ValueCGVisitor valueCGVisitor = new ValueCGVisitor();

    @Override
    public String visit(Program ast, Void param) {
        String code = "";

        for (Definition definition : ast.definitions)
            if (definition instanceof VarDefinition)
                code += definition.accept(this, param);

        code += "call main" + "\n";
        code += "halt" + "\n";

        for (Definition definition : ast.definitions)
            if (definition instanceof FuncDefinition)
                code += definition.accept(this, param);

        return code;
    }

    @Override
    public String visit(FuncDefinition ast, Void param) {
        String code = "";

        code += ast.name + ":" + "\n";
        code += ast.getType().accept(this, null);

        for (VarDefinition var : ast.vars)
            code += var.accept(this, null);

        if (!ast.vars.isEmpty())
            code += "enter " + -ast.vars.getLast().offset + "\n";

        for (Statement stmt : ast.stmts)
            code += stmt.accept(this, null);

        code += "ret 0, 0, 0" + "\n";
        return code;
    }

    @Override
    public String visit(FunctionType ast, Void param) {
        String code = "";

        for (VarDefinition var : ast.params)
            code += var.accept(this, null);

        return code;
    }

    @Override
    public String visit(VarDefinition ast, Void param) {
        return "' * " + ast.getType().toString() + " " + ast.getName()
                + " (offset " + ast.offset + ")" + '\n';
    }

    @Override
    public String visit(Assignment ast, Void param) {
        String code = "";

        code += ast.left.accept(addressCGVisitor, null);
        code += ast.right.accept(valueCGVisitor, null);

        code += ast.right.getType().convertTo(ast.left.getType());

        code += "store" + ast.left.getType().suffix() + "\n";

        return code;
    }

    @Override
    public String visit(Read ast, Void param) {
        String code = "";

        code += ast.expression.accept(addressCGVisitor, null);
        code += "in" + ast.expression.getType().suffix() + "\n";
        code += "store" + ast.expression.getType().suffix() + "\n";

        return code;
    }

    @Override
    public String visit(Write ast, Void param) {
        String code = "";

        code += ast.expression.accept(valueCGVisitor, null);
        code += "out" + ast.expression.getType().suffix() + "\n";

        return code;
    }
}
