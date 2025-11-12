package dsa_java.stack;

import java.util.Stack;

public class reverseaString {

    public static String reverseString(String str){
        Stack<Character> s = new Stack<>();

        int idx = 0;
        while (idx < str.length()) {
            s.push(str.charAt(idx));
            idx++;
        }

        StringBuilder result = new StringBuilder("");

        while (!s.isEmpty()) {
            char top = s.pop();
            result.append(top);
        }

        return result.toString();
    }

    
    public static void main(String[] args) {
        String str = "abc";
        System.out.println(reverseString(str));
        
    }
}

