package dsa_java.string;

public class Palindrome {
    
    public static boolean isPalindrome(String str){
        int n = str.length();

        for (int i = 0; i < n; i++) {
            if(str.charAt(i)!=str.charAt(n-1-i)){
                System.out.println("String is not palindrome");
                return false;
            }

        }
        System.out.println("String is palindrome");
        return true;
    }


    public static void main(String[] args) {
        String str = "cat";
        isPalindrome(str);

    }
}

