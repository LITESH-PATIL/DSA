package dsa_java.function.practiceproblem_java;

public class IsEven {
    public static boolean isEven(int n) {
        return n % 2 == 0;
    }
    public static void main(String[] args) {
        int num = 4;
        System.out.println(num + " is even? " + isEven(num));
    }
}
