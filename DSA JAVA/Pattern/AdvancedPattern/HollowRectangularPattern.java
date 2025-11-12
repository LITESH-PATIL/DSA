package dsa_java.pattern.advancedpattern_java;

public class HollowRectangularPattern {
    
    public static void HollowRecPattern(int totrow,int totcol){
        for (int i = 1; i <= totrow; i++){
            for (int j = 1;j <= totcol;j++){
                if(i == 1 ||i == totrow||j==totcol||j == 1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        HollowRecPattern(4, 5);
    }
}

