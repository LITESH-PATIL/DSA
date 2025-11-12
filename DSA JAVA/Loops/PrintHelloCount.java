package Loops;

public class PrintHelloCount {
    public static void main(String[] args) {
        int count = 0;
        for (int i = 0; i < 5; i++) {
            System.out.println("Hello");
            count++;
            i += 2;
        }
        System.out.println("Total times 'Hello' printed: " + count);
        // Output: 2 times (i=0, i=3)
    }
}