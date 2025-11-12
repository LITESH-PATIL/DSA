package dsa_java.variable_and_datatype;

import java.util.*;
public class Userinput {
    public static void main(String[] args) {
        int a,b;
        System.out.println("Enter the value of a :");
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        System.out.println("Enter the value of b :");
        b = sc.nextInt();
        int sum = a + b;
        int product = a*b;
        System.out.println("Sum :"+sum);
        System.out.println("Product :"+product);
        sc.close();
        
    }
}

