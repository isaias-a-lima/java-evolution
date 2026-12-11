package com.alfredlima.javaevolution;

public class Evolution08PatternMatchingSwitch {

    public static void main(String[] args) {

        Object[] values = {"129", 345, null, 12.5};

        for (Object value : values) {
            int java8 = processJava8(value);
            int java21 = processJava21(value);

            System.out.println("Java 8: " + java8);
            System.out.println("Java 21: " + java21);
            System.out.println(java8 == java21);
        }

    }

    static int processJava8(Object value) {
        if (value instanceof String) {
            String text = (String) value;
            return text.length();
        } else if (value instanceof Integer) {
            Integer number = (Integer) value;
            return number;
        } else {
            return 0;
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
