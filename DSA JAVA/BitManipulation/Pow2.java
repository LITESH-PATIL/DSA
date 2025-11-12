package dsa_java.bitmanipulation;

public class Pow2 {
    public static boolean ispowof2(int n){
        return (n & (n-1)) == 0;
    }
    public static void main(String[] args) {
        System.out.println(ispowof2(13));
        System.out.println(ispowof2(16));
    }
}

