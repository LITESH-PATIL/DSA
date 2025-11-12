package dsa_java.recursion_java;

public class Sumofn {
    public static int sum(int n){
        if(n == 1){
            return 1;
        }
        return n + sum(n-1);
    }
    public static void main(String[] args) {
        int n = 10;
        System.out.print(sum(n));
    }
}

