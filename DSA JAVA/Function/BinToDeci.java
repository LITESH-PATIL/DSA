package dsa_java.function;

import java.util.Scanner;

public class BinToDeci {
    public static int bin_deci(int n){
        int pow = 0;
        int Deci = 0;
        while(n > 0){
            int last_digit = n % 10;
            Deci = (int)(Deci + last_digit*Math.pow(2, pow));
            pow = pow + 1;
            n = n / 10;
        }
        return Deci;
    
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int n = sc.nextInt();
        System.out.print(bin_deci(n));
        

    }
}

