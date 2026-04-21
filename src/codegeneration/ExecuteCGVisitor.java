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
import util.ArgumentsCheck;

public class ExecuteCGVisitor extends AbstractCGVisitor {

    private final CodeGenerator cg;
    private final AddressCGVisitor addressCGVisitor;
    private final ValueCGVisitor valueCGVisitor;

    public ExecuteCGVisitor(CodeGenerator cg) {
        ArgumentsCheck.isNotNull(cg);
        this.cg = cg;
        this.addressCGVisitor = new AddressCGVisitor(cg);
        this.valueCGVisitor = new ValueCGVisitor(cg);
    }

    @Override
    public Void visit(Program ast, Void param) {
        cg.printSource();
        cg.printGlobalVariables();
        for (Definition definition : ast.definitions)
            if (definition instanceof VarDefinition)
                definition.accept(this, param);

        cg.call("main");
        cg.halt();

        for (Definition definition : ast.definitions)
            if (definition instanceof FuncDefinition)
                definition.accept(this, param);

        return null;
    }

    @Override
    public Void visit(FuncDefinition ast, Void param) {
        cg.functionLabel(ast.name);
        ast.getType().accept(this, null);

        if (!ast.vars.isEmpty()) {
            cg.printLocalVariables();
            ast.vars.forEach(var -> var.accept(this, null));
            cg.enter(-ast.vars.getLast().offset);
        }

        for (Statement stmt : ast.stmts) {
            cg.printLine(stmt.getLine());
            cg.printStatement(stmt);
            stmt.accept(this, null);
        }

        cg.ret(0, 0, 0);
        return null;
    }

    @Override
    public Void visit(FunctionType ast, Void param) {
        if (!ast.params.isEmpty())
            cg.printParameters();

        for (VarDefinition var : ast.params)
            var.accept(this, null);

        return null;
    }

    @Override
    public Void visit(VarDefinition ast, Void param) {
        cg.printVarDefinition(ast);

        return null;
    }

    @Override
    public Void visit(Assignment ast, Void param) {
        ast.left.accept(addressCGVisitor, null);
        ast.right.accept(valueCGVisitor, null);

        cg.convertTo(ast.right.getType(), ast.left.getType());
        cg.store(ast.left.getType());

        return null;
    }

    @Override
    public Void visit(Read ast, Void param) {
        ast.expression.accept(addressCGVisitor, null);
        cg.in(ast.expression.getType());
        cg.store(ast.expression.getType());

        return null;
    }

    @Override
    public Void visit(Write ast, Void param) {
        ast.expression.accept(valueCGVisitor, null);
        cg.out(ast.expression.getType());

        return null;
    }
}
