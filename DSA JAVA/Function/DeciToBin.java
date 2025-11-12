package dsa_java.function;


import java.util.Scanner;

public class DeciToBin {
    public static void Dec_Bin(int n){
        int rem = 0;
        int bin = 0;
        int place = 1;
        while(n > 0){
            rem = n % 2;
            bin = bin + (rem * place);
            n = n /2 ;
            place *= 10;
        }
        System.out.println(bin);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number: ");
        int n = sc.nextInt();
        
        Dec_Bin(n); 
        sc.close();
    }
}

