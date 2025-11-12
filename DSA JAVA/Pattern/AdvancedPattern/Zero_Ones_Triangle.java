package dsa_java.pattern.advancedpattern_java;

public class Zero_Ones_Triangle {
    
    public static void Zeros_OnesTriangle(int n){
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if((i+j) % 2 == 0){
                    System.out.print("1");
                }
                else{
                    System.out.print("0");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Zeros_OnesTriangle(5);
    }
}

