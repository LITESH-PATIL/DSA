package dsa_java.bitmanipulation;

public class EvenorOdd {
    public static void oddEven(int n){
        int bitmask = 1;
        if((n & bitmask) == 0) {
            System.out.println("Even");
        }
        else{
            System.out.println("Odd");
        }
    }
    public static void main(String[] args) {
        int num = 37;
        int num1 = 36;
        int num2 = 40;
        oddEven(num);
        oddEven(num1);
        oddEven(num2);

    }
}

