package dsa_java.function;

public class SwapCallByValue{

    public static void swap(int arg1,int arg2) {
        int temp = arg1;
        arg1 = arg2;
        arg2 = arg1;
        System.out.println("arg1 : "+ arg1);
        System.out.println("arg2 : "+ arg2);
    }
    public static void main(String[] args) {
        int a = 5;
        int b = 10;
        swap(a, b);

        System.out.println("a :"+ a);
        System.out.println("b :"+ b);

    }
}
