package codegeneration;

import ast.definitions.VarDefinition;
import ast.types.CharType;
import ast.types.IntType;
import ast.types.Type;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class CodeGenerator implements AutoCloseable{

    private final PrintWriter out;

    public CodeGenerator(String outputFile) throws FileNotFoundException {
        this.out = new PrintWriter(outputFile);
    }

    public void convertTo(Type t1, Type t2) {
        if (t1.equals(t2))
            return;

        if (t1.equals(CharType.getInstance())) {
            if (t2.equals(IntType.getInstance()))
                out.println("\tb2i");
            else {
                out.println("\tb2i");
                out.println("\ti2f");
            }
        }

        if (t1.equals(IntType.getInstance())) {
            if (t2.equals(CharType.getInstance()))
                out.println("\ti2b");
            else
                out.println("\ti2f");
        }

        else {
            if (t2.equals(CharType.getInstance())) {
                out.println("\tf2i");
                out.println("\ti2b");
            } else {
                out.println("\tf2i");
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
                out.println("\tlt" + type.suffix());
                break;
            case ">":
                out.println("\tgt" + type.suffix());
                break;
            case "<=":
                out.println("\tle" + type.suffix());
                break;
            case ">=":
                out.println("\tge" + type.suffix());
                break;
            case "==":
                out.println("\teq" + type.suffix());
                break;
            case "!=":
                out.println("\tne" + type.suffix());
                break;
            default:
                assert false: "Wrong comparison operator.";
        }
    }

    public void logical(String op) {
        switch (op) {
            case "&&":
                out.println("\tand");
                break;
            case "||":
                out.println("\tor");
                break;
            default:
                assert false: "Wrong logical operator";
        }
    }

    public void not() {
        out.println("\tnot");
    }

    public void pusha(int address) {
        out.println("\tpusha " + address);
    }

    public void pushb(char character) {
        out.println("\tpushb " + (int) character);
    }

    public void pushi(int integer) {
        out.println("\tpushi " + integer);
    }

    public void pushf(double floatingPoint) {
        out.println("\tpushf " + floatingPoint);
    }

    public void pushBP() {
        out.println("\tpush BP");
    }

    public void add(Type type) {
        out.println("\tadd" + type.suffix());
    }

    public void sub(Type type) {
        out.println("\tsub" + type.suffix());
    }

    public void div(Type type) {
        out.println("\tdiv" + type.suffix());
    }

    public void mul(Type type) {
        out.println("\tmul" + type.suffix());
    }

    public void mod(Type type) {
        out.println("\tmod" + type.suffix());
    }

    public void load(Type type) {
        out.println("\tload" + type.suffix());
    }

    public void store(Type type) {
        out.println("\tstore" + type.suffix());
    }

    public void in(Type type) {
        out.println("\tin" + type.suffix());
    }

    public void out(Type type) {
        out.println("\tout" + type.suffix());
    }

    public void functionLabel(String name) {
        out.println(name + ":");
    }

    public void enter(int funcSize) {
        out.println("\tenter " + funcSize);
    }

    public void ret(int a, int b, int c) {
        out.println("\tret " + a + ", " + b + ", " + c);
    }

    public void call(String func) {
        out.println("\tcall " + func);
    }

    public void halt() {
        out.println("\thalt");
    }

    public void printVarDefinition(VarDefinition vd) {
        out.println("' * " + vd.getType().toString() + " " + vd.getName()
                + " (offset " + vd.offset + ")");
    }

    public void printLine(int line) {
        out.println("#line\t" + line);
    }

    @Override
    public void close() {
        out.close();
    }
}
