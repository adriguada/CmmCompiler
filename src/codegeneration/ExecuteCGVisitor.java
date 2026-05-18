package codegeneration;

import ast.expStmt.Assignment;
import ast.expStmt.FuncInvocation;
import ast.Program;
import ast.definitions.Definition;
import ast.definitions.FuncDefinition;
import ast.definitions.VarDefinition;
import ast.expStmt.Increment;
import ast.statements.*;
import ast.types.FunctionType;
import ast.types.VoidType;
import codegeneration.util.CgDTO;

public class ExecuteCGVisitor extends AbstractCGVisitor<CgDTO, Void> {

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
    public Void visit(Program ast, CgDTO dto) {
        cg.printSource();
        cg.printGlobalVariables();
        for (Definition definition : ast.definitions)
            if (definition instanceof VarDefinition)
                definition.accept(this, null);

        cg.call("main");
        cg.halt();

        for (Definition definition : ast.definitions)
            if (definition instanceof FuncDefinition)
                definition.accept(this, null);

        return null;
    }

    @Override
    public Void visit(FuncDefinition ast, CgDTO dto) {
        cg.label(ast.name);
        ast.getType().accept(this, null);

        int bytesLocals = 0;
        if (!ast.vars.isEmpty()) {
            cg.printLocalVariables();
            ast.vars.forEach(var -> var.accept(this, null));
            bytesLocals = -ast.vars.getLast().offset;
        }
        cg.enter(bytesLocals);

        int bytesReturn = ((FunctionType) ast.type).returnType.numberOfBytes();
        int bytesParams = 0;
        if (!((FunctionType) ast.type).params.isEmpty())
            bytesParams = ((FunctionType) ast.type).params.getFirst().offset
                    + ((FunctionType) ast.type).params.getFirst().getType().numberOfBytes()
                    - 4;

        dto = new CgDTO(bytesReturn,
                bytesLocals,
                bytesParams,
                ((FunctionType) ast.type).returnType);

        for (Statement stmt : ast.stmts) {
            cg.printLine(stmt.getLine());
            cg.printStatement(stmt);
            stmt.accept(this, dto);
        }

        if (((FunctionType) ast.type).returnType instanceof VoidType)
            cg.ret(bytesReturn, bytesLocals, bytesParams);

        return null;
    }

    @Override
    public Void visit(FunctionType ast, CgDTO dto) {
        if (!ast.params.isEmpty())
            cg.printParameters();

        for (VarDefinition var : ast.params)
            var.accept(this, null);

        return null;
    }

    @Override
    public Void visit(VarDefinition ast, CgDTO dto) {
        cg.printVarDefinition(ast);

        return null;
    }

    @Override
    public Void visit(Assignment ast, CgDTO dto) {
        ast.left.accept(addressCGVisitor, null);
        ast.right.accept(valueCGVisitor, null);

        cg.convertTo(ast.right.getType(), ast.left.getType());
        cg.store(ast.left.getType());

        return null;
    }

    @Override
    public Void visit(CompAssignment ast, CgDTO dto) {
        ast.left.accept(addressCGVisitor, null);

        ast.left.accept(valueCGVisitor, null);
        ast.right.accept(valueCGVisitor, null);
        cg.convertTo(ast.right.getType(), ast.left.getType());

        cg.compound(ast.operator, ast.left.getType());

        cg.store(ast.left.getType());

        return null;
    }

    @Override
    public Void visit(Read ast, CgDTO dto) {
        ast.expression.accept(addressCGVisitor, null);
        cg.in(ast.expression.getType());
        cg.store(ast.expression.getType());

        return null;
    }

    @Override
    public Void visit(Write ast, CgDTO dto) {
        ast.expression.accept(valueCGVisitor, null);
        cg.out(ast.expression.getType());

        return null;
    }

    @Override
    public Void visit(While ast, CgDTO dto) {
        String conditionLabel = cg.nextLabel(),
        exitLabel = cg.nextLabel();

        cg.label(conditionLabel);

        ast.condition.accept(valueCGVisitor, null);
        cg.jz(exitLabel);

        for (Statement stmt : ast.body) {
            cg.printLine(stmt.getLine());
            cg.printStatement(stmt);
            stmt.accept(this, dto);
        }
        cg.jmp(conditionLabel);

        cg.label(exitLabel);

        return null;
    }

    @Override
    public Void visit(IfElse ast, CgDTO dto) {
        String elseLabel = cg.nextLabel(),
        exitLabel = cg.nextLabel();

        ast.condition.accept(valueCGVisitor, null);
        if (ast.elseBody.isEmpty())
            cg.jz(exitLabel);
        else
            cg.jz(elseLabel);

        for (Statement stmt : ast.ifBody) {
            cg.printLine(stmt.getLine());
            cg.printStatement(stmt);
            stmt.accept(this, dto);
        }

        cg.jmp(exitLabel);

        if (!ast.elseBody.isEmpty()) {
            cg.label(elseLabel);
            for (Statement stmt : ast.elseBody) {
                cg.printLine(stmt.getLine());
                cg.printStatement(stmt);
                stmt.accept(this, dto);
            }
        }

        cg.label(exitLabel);

        return null;
    }

    @Override
    public Void visit(Return ast, CgDTO dto) {
        ast.expression.accept(valueCGVisitor, null);
        cg.convertTo(ast.expression.getType(), dto.returnType);

        cg.ret(dto.bytesReturn, dto.bytesLocals, dto.bytesParams);

        return null;
    }

    @Override
    public Void visit(FuncInvocation ast, CgDTO dto) {
        ast.accept(valueCGVisitor, null);

        if (!(ast.getType() instanceof VoidType))
            cg.pop(ast.getType());

        return null;
    }

    @Override
    public Void visit(Increment ast, CgDTO dto) {
        String op = ast.leftOp == null ? ast.rightOp : ast.leftOp;

        ast.expression.accept(addressCGVisitor, null);

        ast.expression.accept(valueCGVisitor, null);
        cg.increment(op, ast.expression.getType());

        cg.store(ast.expression.getType());
        return null;
    }
}
