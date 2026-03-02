package ast.types;

import util.ArgumentsCheck;

import java.util.List;

public class RecordType implements Type {

    public List<RecordField> fields;

    public RecordType(List<RecordField> fields) {
        ArgumentsCheck.isNotNull(fields);
        ArgumentsCheck.isNotEmpty(fields);
        this.fields = fields;
    }

    @Override
    public String toString() {
        return "RecordType ( " + fields.size() + " fields )";
    }
}
