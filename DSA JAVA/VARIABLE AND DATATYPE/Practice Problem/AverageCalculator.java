package dsa_java.variable_and_datatype.practice_problem;

import java.util.Scanner;

public class AverageCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number A: ");
        int A = sc.nextInt();

        System.out.print("Enter number B: ");
        int B = sc.nextInt();

        System.out.print("Enter number C: ");
        int C = sc.nextInt();

        int sum = A + B + C;
        float average = sum / 3.0f;

        System.out.println("Average is: " + average);

        sc.close();
    }
}

