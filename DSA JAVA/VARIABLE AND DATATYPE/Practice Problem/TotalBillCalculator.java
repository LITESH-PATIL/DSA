package dsa_java.variable_and_datatype.practice_problem;

import java.util.Scanner;

public class TotalBillCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter pencil cost: ");
        float pencil = sc.nextFloat();

        System.out.print("Enter pen cost: ");
        float pen = sc.nextFloat();

        System.out.print("Enter eraser cost: ");
        float eraser = sc.nextFloat();

        float total = pencil + pen + eraser;
        float gst = total * 0.18f;
        float finalBill = total + gst;

        System.out.println("Total (without GST): " + total);
        System.out.println("Total GST (18%): " + gst);
        System.out.println("Final bill (with GST): " + finalBill);

        sc.close();
    }
}

