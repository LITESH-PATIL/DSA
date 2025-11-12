package dsa_java.pattern.advancedpattern_java;

public class ButterflyPattern {
    public static void BPattern(int n){
        // Upper half
        for (int l = 1; l <= n; l++) {
            for(int i = 1; i <= l; i++){
                System.out.print("*");
            }
            for(int i = 1; i <= 2*(n-l); i++){
                System.out.print(" ");
            }
            for(int i = 1; i <= l; i++){
                System.out.print("*");
            }
            System.out.println();
        }

        // Lower half
        for (int l = n; l >= 1; l--) {
            for(int i = 1; i <= l; i++){
                System.out.print("*");
            }
            for(int i = 1; i <= 2*(n-l); i++){
                System.out.print(" ");
            }
            for(int i = 1; i <= l; i++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        BPattern(4);
    }
}

