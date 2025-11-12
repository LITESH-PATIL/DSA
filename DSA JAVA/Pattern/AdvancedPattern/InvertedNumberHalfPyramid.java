package dsa_java.pattern.advancedpattern_java;

public class InvertedNumberHalfPyramid {
    public static void NumberPyramid(int n){
        for(int i = 1;i <= n;i++){
            for(int j = 1;j <=n-i+1;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        NumberPyramid(5);
    }
}

