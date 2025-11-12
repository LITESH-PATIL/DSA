package Function;

public class Factorial {
    public static void factorial(int a){
        if(a <= 1){
            System.out.println(a);
        }
        else{
            int fact = 1;
            for (int i = 1; i <= a; i++){
                fact = fact * i;
            }
            System.out.println(fact);
        }
        
    }
    public static void main(String[] args) {
        int a = 5;
        factorial(a);
    }
}
