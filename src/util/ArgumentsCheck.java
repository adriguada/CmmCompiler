package util;

import java.util.List;

public class ArgumentsCheck {

    public static void isNotNull(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("Argument is null");
        }
    }

    public static void isNotEmpty(List<?> list) {
        if (list == null) {
            throw new IllegalArgumentException("Argument is null");
        }

        if (list.isEmpty()) {
            throw new IllegalArgumentException("List is empty");
        }
    }
}
