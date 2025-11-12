package dsa_java.recursion_java;

public class TilingProblem {
    public static int tilingP(int n){
        if ( n == 0 || n == 1 ) {
            return 1;
        }
        int fnm1 = tilingP(n-1);
        int fnm2 = tilingP(n-2);
        return fnm1 + fnm2;
    }
    public static void main(String[] args) {
        int n = 4;
        System.out.println(tilingP(n));
    }
}

