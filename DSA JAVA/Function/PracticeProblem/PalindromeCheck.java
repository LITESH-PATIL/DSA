package dsa_java.function.practiceproblem_java;

public class PalindromeCheck {
    public static boolean isPalindrome(int n) {
        int original = n, rev = 0;
        while (n > 0) {
            rev = rev * 10 + n % 10;
            n /= 10;
        }
        return original == rev;
    }
    public static void main(String[] args) {
        int num = 121;
        System.out.println(num + " is palindrome? " + isPalindrome(num));
    }
}
