package codegeneration;

import ast.expressions.*;
import ast.types.IntType;
import ast.types.Type;

public class ValueCGVisitor extends AbstractCGVisitor {

    AddressCGVisitor addressCGVisitor = new AddressCGVisitor();

    @Override
    public String visit(Arithmetic exp, Void param) {
        String code = "";

        code += exp.left.accept(this, null);
        code += exp.left.getType().convertTo(exp.getType());

        code += exp.right.accept(this, null);
        code += exp.right.getType().convertTo(exp.getType());

        switch (exp.operator) {
            case "+":
                code += "add" + exp.getType().suffix() + "\n";
                break;
            case "-":
                code += "sub" + exp.getType().suffix() + "\n";
                break;
            case "/":
                code += "div" + exp.getType().suffix() + "\n";
                break;
            case "*":
                code += "mul" + exp.getType().suffix() + "\n";
                break;
            case "%":
                code += "mod" + exp.getType().suffix() + "\n";
                break;
            default:
                assert false: "Wrong arithmetic operator";
        }

        return code;
    }

    @Override
    public String visit(Cast exp, Void param) {
        String code = "";

        code += exp.casting.accept(this, null);
        code += exp.casting.getType().convertTo(exp.castType);

        return code;
    }

    @Override
    public String visit(CharLiteral exp, Void param) {
        return "pushb " + (int) exp.value + "\n";
    }

    @Override
    public String visit(Comparison exp, Void param) {
        String code = "";

        Type superType = exp.getType()
                .superType(exp.left.getType())
                .superType(exp.right.getType());

        code += exp.left.accept(this, null);
        code += exp.left.getType().convertTo(superType);

        code += exp.right.accept(this, null);
        code += exp.right.getType().convertTo(superType);

        switch (exp.operator) {
            case "<":
                code += "lt" + superType.suffix() + "\n";
                break;
            case ">":
                code += "gt" + superType.suffix() + "\n";
                break;
            case "<=":
                code += "le" + superType.suffix() + "\n";
                break;
            case ">=":
                code += "ge" + superType.suffix() + "\n";
                break;
            case "==":
                code += "eq" + superType.suffix() + "\n";
                break;
            case "!=":
                code += "ne" + superType.suffix() + "\n";
                break;
            default:
                assert false: "Wrong comparison operator.";
        }

        return code;
    }

    @Override
    public String visit(DoubleLiteral exp, Void param) {
        return "pushf " + exp.value + "\n";
    }

    @Override
    public String visit(IntLiteral exp, Void param) {
        return "pushi " + exp.value + "\n";
    }

    @Override
    public String visit(Logical exp, Void param) {
        String code = "";

        code += exp.left.accept(this, null);
        code += exp.left.getType().convertTo(IntType.getInstance());

        code += exp.right.accept(this, null);
        code += exp.right.getType().convertTo(IntType.getInstance());

        switch (exp.operator) {
            case "&&":
                code += "and" + "\n";
                break;
            case "||":
                code += "or" + "\n";
                break;
            default:
                assert false: "Wrong logical operator";
        }

        return code;
    }

    @Override
    public String visit(Negation exp, Void param) {
        String code = "";

        code += exp.expression.accept(this, null);
        code += exp.expression.getType().convertTo(IntType.getInstance());

        code += "not" + "\n";

        return code;
    }

    @Override
    public String visit(UnaryMinus exp, Void param) {
        String code = "";

        code += "push" + exp.getType().suffix() + " 0" + "\n";

        code += exp.expression.accept(this, null);
        code += exp.expression.getType().convertTo(exp.getType());

        code += "sub" + exp.getType().suffix() + "\n";

        return code;
    }

    @Override
    public String visit(Variable exp, Void param) {
        String code = "";

        code += exp.accept(addressCGVisitor, null);
        code += "load" + exp.getType().suffix() + "\n";

        return code;
    }
}
