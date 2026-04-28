package codegeneration.util;

import ast.types.Type;
import util.ArgumentsCheck;

public class CgDTO {

    public int bytesReturn, bytesLocals, bytesParams;
    public Type returnType;

    public CgDTO(int bytesReturn, int bytesLocals, int bytesParams, Type returnType) {
        ArgumentsCheck.isNotNull(returnType);
        ArgumentsCheck.isTrue(bytesReturn >= 0);
        ArgumentsCheck.isTrue(bytesLocals >= 0);
        ArgumentsCheck.isTrue(bytesParams >= 0);

        this.bytesReturn = bytesReturn;
        this.bytesLocals = bytesLocals;
        this.bytesParams = bytesParams;
        this.returnType = returnType;
    }

}
