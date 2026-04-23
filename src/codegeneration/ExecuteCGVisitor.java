package codegeneration;

import ast.Program;
import ast.definitions.Definition;
import ast.definitions.FuncDefinition;
import ast.definitions.VarDefinition;
import ast.statements.*;
import ast.types.FunctionType;

public class ExecuteCGVisitor extends AbstractCGVisitor {

    private CodeGenerator cg;
    private AddressCGVisitor addressCGVisitor;
    private ValueCGVisitor valueCGVisitor;

    private static ExecuteCGVisitor instance;

    public static ExecuteCGVisitor getInstance() {
        if (instance == null)
            instance = new ExecuteCGVisitor();
        return instance;
    }

    public void setValueCGVisitor(ValueCGVisitor valueCGVisitor) {
        this.valueCGVisitor = valueCGVisitor;
    }

    public void setAddressCGVisitor(AddressCGVisitor addressCGVisitor) {
        this.addressCGVisitor = addressCGVisitor;
    }

    public void setCg(CodeGenerator cg) {
        this.cg = cg;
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
        cg.label(ast.name);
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

    @Override
    public Void visit(While ast, Void param) {
        String conditionLabel = cg.nextLabel(),
        exitLabel = cg.nextLabel();

        cg.label(conditionLabel);

        ast.condition.accept(valueCGVisitor, null);
        cg.jz(exitLabel);

        ast.body.forEach(stmt -> stmt.accept(this, null));
        cg.jmp(conditionLabel);

        cg.label(exitLabel);

        return null;
    }

    @Override
    public Void visit(IfElse ast, Void param) {
        String elseLabel = cg.nextLabel(),
        exitLabel = cg.nextLabel();

        ast.condition.accept(valueCGVisitor, null);
        if (ast.elseBody.isEmpty())
            cg.jz(exitLabel);
        else
            cg.jz(elseLabel);

        ast.ifBody.forEach(stmt -> stmt.accept(this, null));
        cg.jmp(exitLabel);

        if (!ast.elseBody.isEmpty()) {
            cg.label(elseLabel);
            ast.elseBody.forEach(stmt -> stmt.accept(this, null));
        }

        cg.label(exitLabel);

        return null;
    }
}
