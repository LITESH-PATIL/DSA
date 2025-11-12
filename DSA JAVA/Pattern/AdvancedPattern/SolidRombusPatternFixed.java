package dsa_java.pattern.advancedpattern_java;

public class SolidRombusPatternFixed {

    public static void SolidRombus(int n) {
        for (int i = 1; i <= n; i++) {
            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Print stars
            for (int j = 1; j <= n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String args[]) {
        SolidRombus(4);
    }
}
