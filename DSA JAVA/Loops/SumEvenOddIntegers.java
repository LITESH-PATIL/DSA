package dsa_java.loops;

import java.util.Scanner;

public class SumEvenOddIntegers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int evenSum = 0, oddSum = 0;
        System.out.println("Enter integers (type 0 to stop):");
        while (true) {
            int num = sc.nextInt();
            if (num == 0) break;
            if (num % 2 == 0) evenSum += num;
            else oddSum += num;
        }
        System.out.println("Sum of even numbers: " + evenSum);
        System.out.println("Sum of odd numbers: " + oddSum);
        sc.close();
    }
}
