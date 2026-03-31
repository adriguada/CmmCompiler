package ast.types;

import semantic.Visitor;
import util.ArgumentsCheck;

import java.util.List;

public class RecordType extends AbstractType {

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

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> visitor, TP param) {
        return visitor.visit(this, param);
    }
}
