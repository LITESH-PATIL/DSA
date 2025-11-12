package dsa_java.recursion_java;

public class Optimizedpow {
    public static int pow(int x,int n){
        if(n == 0){
            return 1;
        }
        int p = pow(x, n/2);
        if(n % 2 == 0){
            return p * p;
        }
        else{
            return x * p * p;
        }
    }
    public static void main(String[] args) {
        System.out.println(pow(2,10));
        System.out.println(pow(2,9));
    }
}

