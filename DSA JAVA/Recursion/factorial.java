package dsa_java.recursion_java;

public class factorial {
    public static int fact(int n){
        if (n <= 1) {
            return 1;
        }
        return n * fact(n-1);
    }
    public static void main(String[] args) {
        int n = 5;
        System.out.print(fact(n));
    }
}

