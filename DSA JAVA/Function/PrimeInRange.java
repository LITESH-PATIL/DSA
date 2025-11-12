package dsa_java.function;

import java.util.Scanner;

public class PrimeInRange {
    public static void PrintPrime(int n){
        for (int i = 2; i <= n; i++){
            if(IsPrime(i)){
                System.out.print(i+" ");
            }
        }
    }

    public static boolean IsPrime(int n){
        if(n == 2){
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if(n % i == 0){
                return false;
            }                
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = sc.nextInt();
        PrintPrime(n);
        sc.close();
    }
}

