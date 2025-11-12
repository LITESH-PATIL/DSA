package dsa_java.variable_and_datatype.practice_problem;

public class TypeResultExpression {
    public static void main(String[] args) {
        byte b = 4;
        char c = 'a';         // ASCII of 'a' is 97
        short s = 512;
        int i = 1000;
        float f = 3.14f;
        double d = 99.9954;

        // Result of each sub-expression:
        float part1 = f * b;          // float * byte → float
        int part2 = i % c;            // int % char → int
        double part3 = d * s;         // double * short → double

        // Final expression
        double result = part1 + part2 - part3;

        System.out.println("f * b = " + part1);
        System.out.println("i % c = " + part2 + " (since 'a' = 97)");
        System.out.println("d * s = " + part3);
        System.out.println("Final Result = " + result);
    }
}

