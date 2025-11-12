package dsa_java.pattern.advancedpattern_java;

public class SolidRombusPattern {

    public static void SolidRombus(int n) {

        int i, j;
        int space = n/2;
        for (int l = 1; l <= (n/2)+1; l++) {
            for (i = 1; i <= space; i++) {
                System.out.print("_");
            }
            space--;
            for(j = 1;j <= (n/2)+1;j++){
                System.out.print("*");
            }
            System.out.println();

        }

    }

    public static void main(String args[]) {
        SolidRombus(9);
    }
}

