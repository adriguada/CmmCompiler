package codegeneration;

import ast.definitions.VarDefinition;
import ast.statements.Statement;
import ast.types.CharType;
import ast.types.IntType;
import ast.types.Type;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class CodeGenerator implements AutoCloseable {

    private final PrintWriter out;
    private final String inputFile;

    private int label = 1;

    public CodeGenerator(String inputFile, String outputFile)
            throws FileNotFoundException {
        this.out = new PrintWriter(outputFile);
        this.inputFile = inputFile;
    }

    public String nextLabel() {
        return "label" + label++;
    }

    public void convertTo(Type t1, Type t2) {
        if (t1.equals(t2))
            return;

        if (t1.equals(CharType.getInstance())) {
            if (t2.equals(IntType.getInstance()))
                out.println("\t\tb2i");
            else {
                out.println("\t\tb2i");
                out.println("\t\ti2f");
            }
        }

        else if (t1.equals(IntType.getInstance())) {
            if (t2.equals(CharType.getInstance()))
                out.println("\t\ti2b");
            else
                out.println("\t\ti2f");
        }

        else {
            if (t2.equals(CharType.getInstance())) {
                out.println("\t\tf2i");
                out.println("\t\ti2b");
            } else {
                out.println("\t\tf2i");
            }
        }
    }

    public void arithmetic(String op, Type type) {
        switch (op) {
            case "+":
                add(type);
                break;
            case "-":
                sub(type);
                break;
            case "/":
                div(type);
                break;
            case "*":
                mul(type);
                break;
            case "%":
                mod(type);
                break;
            default:
                assert false: "Wrong arithmetic operator";
        }
    }

    public void comparison(String op, Type type) {
        switch (op) {
            case "<":
                out.println("\t\tlt" + type.suffix());
                break;
            case ">":
                out.println("\t\tgt" + type.suffix());
                break;
            case "<=":
                out.println("\t\tle" + type.suffix());
                break;
            case ">=":
                out.println("\t\tge" + type.suffix());
                break;
            case "==":
                out.println("\t\teq" + type.suffix());
                break;
            case "!=":
                out.println("\t\tne" + type.suffix());
                break;
            default:
                assert false: "Wrong comparison operator.";
        }
    }

    public void logical(String op) {
        switch (op) {
            case "&&":
                out.println("\t\tand");
                break;
            case "||":
                out.println("\t\tor");
                break;
            default:
                assert false: "Wrong logical operator";
        }
    }

    public void compound(String op, Type type) {
        switch (op) {
            case "+": case "-": case "*": case "/": case "%":
                arithmetic(op, type);
                break;
            case "&": case "|":
                logical(op.repeat(2));
                convertTo(IntType.getInstance(), type);
                break;
            default:
                assert false : "Unknown operator " + op;
        }
    }

    public void increment(String op, Type type) {
        pushi(1);
        convertTo(IntType.getInstance(), type);

        switch (op) {
            case "++":
                out.println("\t\tadd" + type.suffix());
                break;
            case "--":
                out.println("\t\tsub" + type.suffix());
                break;
            default:
                assert false: "Unknown operator " + op;
        }
    }

    public void not() {
        out.println("\t\tnot");
    }

    public void pusha(int address) {
        out.println("\t\tpusha " + address);
    }

    public void pushb(char character) {
        out.println("\t\tpushb " + (int) character);
    }

    public void pushi(int integer) {
        out.println("\t\tpushi " + integer);
    }

    public void pushf(double floatingPoint) {
        out.println("\t\tpushf " + floatingPoint);
    }

    public void pushBP() {
        out.println("\t\tpush BP");
    }

    public void add(Type type) {
        out.println("\t\tadd" + type.suffix());
    }

    public void sub(Type type) {
        out.println("\t\tsub" + type.suffix());
    }

    public void div(Type type) {
        out.println("\t\tdiv" + type.suffix());
    }

    public void mul(Type type) {
        out.println("\t\tmul" + type.suffix());
    }

    public void mod(Type type) {
        out.println("\t\tmod" + type.suffix());
    }

    public void load(Type type) {
        out.println("\t\tload" + type.suffix());
    }

    public void store(Type type) {
        out.println("\t\tstore" + type.suffix());
    }

    public void in(Type type) {
        out.println("\t\tin" + type.suffix());
    }

    public void out(Type type) {
        out.println("\t\tout" + type.suffix());
    }

    public void jz(String jump) {
        out.println("\t\tjz " + jump);
    }

    public void jmp(String jump) {
        out.println("\t\tjmp " + jump);
    }

    public void label(String name) {
        out.println(name + ":");
    }

    public void enter(int funcSize) {
        out.println("\t\tenter " + funcSize);
    }

    public void ret(int a, int b, int c) {
        out.println("\t\tret " + a + ", " + b + ", " + c);
    }

    public void call(String func) {
        out.println("call " + func);
    }

    public void halt() {
        out.println("halt\n");
    }

    public void pop(Type type) {
        out.println("pop" + type.suffix());
    }

    public void printVarDefinition(VarDefinition vd) {
        out.println("\t\t' * " + vd.getType().toString() + " " + vd.getName()
                + " (offset " + vd.offset + ")");
    }

    public void printLine(int line) {
        out.println("\n#line\t" + line);
    }

    public void printGlobalVariables() {
        out.println("\n\t\t' * Global variables:");
    }

    public void printLocalVariables() {
        out.println("\t\t' * Local variables:");
    }

    public void printParameters() {
        out.println("\n\t\t' * Parameters:");
    }

    public void printSource() {
        out.println("#source \"../" + inputFile + "\"");
    }

    public void printStatement(Statement s) {
        out.println("\t\t' * " + s);
    }

    @Override
    public void close() {
        out.close();
    }
}
