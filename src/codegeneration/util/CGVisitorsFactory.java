package codegeneration.util;

import codegeneration.AddressCGVisitor;
import codegeneration.CodeGenerator;
import codegeneration.ExecuteCGVisitor;
import codegeneration.ValueCGVisitor;

public class CGVisitorsFactory {
    public static ExecuteCGVisitor visitorForExecuteCG(
            CodeGenerator codeGenerator) {
        ExecuteCGVisitor executeCGVisitor = ExecuteCGVisitor.getInstance();
        ValueCGVisitor valueCGVisitor = visitorForValueCG(codeGenerator);
        AddressCGVisitor addressCGVisitor = visitorForAddressCG(codeGenerator);

        executeCGVisitor.setAddressCGVisitor(addressCGVisitor);
        executeCGVisitor.setValueCGVisitor(valueCGVisitor);
        executeCGVisitor.setCg(codeGenerator);

        return executeCGVisitor;
    }

    public static ValueCGVisitor visitorForValueCG(CodeGenerator codeGenerator) {
        ValueCGVisitor valueCGVisitor = ValueCGVisitor.getInstance();
        AddressCGVisitor addressCGVisitor = visitorForAddressCG(codeGenerator);

        valueCGVisitor.setAddressCGVisitor(addressCGVisitor);
        valueCGVisitor.setCg(codeGenerator);

        return valueCGVisitor;
    }

    public static AddressCGVisitor visitorForAddressCG(CodeGenerator codeGenerator) {
        AddressCGVisitor addressCGVisitor = AddressCGVisitor.getInstance();
        ValueCGVisitor valueCGVisitor = ValueCGVisitor.getInstance();

        valueCGVisitor.setAddressCGVisitor(addressCGVisitor);
        valueCGVisitor.setCg(codeGenerator);

        addressCGVisitor.setCg(codeGenerator);
        addressCGVisitor.setValueCGVisitor(valueCGVisitor);

        return addressCGVisitor;
    }
}
