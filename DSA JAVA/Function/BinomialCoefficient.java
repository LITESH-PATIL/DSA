package dsa_java.function;

public class BinomialCoefficient {

    public static int factorial(int a){
        if(a <= 1){
            return 1;
        }
        int fact = 1;
        for (int i = 2; i <= a; i++) {
            fact = fact * i;
        }
        return fact;
    }

    public static int binomial_coefficient(int a,int b,int c){
        int BC = (a/(b * c));
        return BC;
    }
    public static void main(String[] args) {
        int n = 5;
        int r = 3;
        int a,b,c;
        a = factorial(n);
        b = factorial(r); 
        c = factorial(n-r);
        System.out.println("BinomialCoefficient: "+binomial_coefficient(a, b, c));
        
    }
}

