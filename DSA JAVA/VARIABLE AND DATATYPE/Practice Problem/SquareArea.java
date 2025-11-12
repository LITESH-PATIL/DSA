package dsa_java.variable_and_datatype.practice_problem;

import java.util.Scanner;

public class SquareArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side of square: ");
        int side = sc.nextInt();

        int area = side * side;
        System.out.println("Area of square: " + area);

        sc.close();
    }
}

