package com.alfredlima.javaevolution;

public class Evolution08PatternMatchingSwitch {

    public static void main(String[] args) {

        //Java 8
        System.out.println(processJava8("129"));
        System.out.println(processJava8(345));
        System.out.println(processJava8(null));

        //Java 21
        System.out.println(processJava21("129"));
        System.out.println(processJava21(345));
        System.out.println(processJava21(null));

    }

    static int processJava8(Object value) {
        if (value instanceof String) {
            String text = (String) value;
            return text.length();
        } else if (value instanceof  Integer) {
            Integer number = (Integer) value;
            return  number;
        } else {
            return  0;
        }
    }

    static int processJava21(Object value) {
        return switch (value) {
            case String text -> text.length();
            case Integer number -> number;
            case null -> 0;
            default -> 0;
        };
    }


}
