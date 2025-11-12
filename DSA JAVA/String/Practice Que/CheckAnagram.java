package dsa_java.string.practice_que;

import java.util.Arrays;
public class CheckAnagram {
    public static boolean isAnagram(String str1, String str2) {
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        return Arrays.equals(arr1, arr2);
    }
    public static void main(String[] args) {
        String s1 = "race";
        String s2 = "care";
        System.out.println(isAnagram(s1, s2)); // Output: true
    }
}

