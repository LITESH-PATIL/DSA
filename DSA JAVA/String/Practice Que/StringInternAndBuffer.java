package dsa_java.string.practice_que;

public class StringInternAndBuffer {
    public static void main(String[] args) {
        // a. intern() method
        String s1 = new String("hello");
        String s2 = "hello";
        System.out.println(s1 == s2); // false
        System.out.println(s1.intern() == s2); // true

        // b. StringBuffer example
        StringBuffer sb = new StringBuffer("Hello");
        sb.append(" World");
        System.out.println(sb); // Output: Hello World

        // 3. String replace example
        String str = "ApnaCollege".replace("l", "");
        System.out.println(str); // Output: ApnaCoege

        // 4. Anagram check example
        String a = "race";
        String b = "care";
        char[] arr1 = a.toCharArray();
        char[] arr2 = b.toCharArray();
        java.util.Arrays.sort(arr1);
        java.util.Arrays.sort(arr2);
        boolean isAnagram = java.util.Arrays.equals(arr1, arr2);
        System.out.println(isAnagram); // true
    }
}
