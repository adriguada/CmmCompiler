package ast.types;

import ast.expressions.FieldAccess;
import semantic.Visitor;
import util.ArgumentsCheck;

import java.util.List;
import java.util.Optional;

public class RecordType extends AbstractType {

    public List<RecordField> fields;

    public RecordType(List<RecordField> fields) {
        ArgumentsCheck.isNotNull(fields);
        ArgumentsCheck.isNotEmpty(fields);
        this.fields = fields;
    }

    @Override
    public Type dot(String field, FieldAccess ast) {
        Optional<RecordField> result = fields.stream()
                .filter(f -> f.name.equals(field))
                .findFirst();

        if (result.isPresent())
            return result.get().type;

        return new ErrorType(ast.getLine(), ast.getColumn(),
                "Record field " + field + " not defined");
    }

    @Override
    public int numberOfBytes() {
        return fields.stream()
                .mapToInt(rf -> rf.type.numberOfBytes())
                .sum();
    }

    public RecordField getField(String field) {
        return fields.stream()
                .filter(f -> f.name.equals(field))
                .findFirst()
                .orElse(null);
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }

    @Override
    public String toString() {
        return "RecordType ( " + fields.size() + " fields )";
    }
}
