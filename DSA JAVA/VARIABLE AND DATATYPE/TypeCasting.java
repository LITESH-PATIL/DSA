package dsa_java.variable_and_datatype;

import java.util.*;
public class TypeCasting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Marks");
        float marks = sc.nextFloat(); // 99.999f
        // int a = marks; Lossy convesion error; 99
        int a = (int) marks;
        System.out.println(marks);
        System.out.println(a); 
        sc.close();
    }
}

