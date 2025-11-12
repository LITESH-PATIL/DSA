package dsa_java.function.practiceproblem_java;

public class MathMethodsDemo {
    public static void main(String[] args) {
        int a = 5, b = 10;
        System.out.println("Min: " + Math.min(a, b));
        System.out.println("Max: " + Math.max(a, b));
        System.out.println("Sqrt of 16: " + Math.sqrt(16));
        System.out.println("2^3: " + Math.pow(2, 3));
        // Math.avg() does not exist, use manual average
        System.out.println("Avg: " + ((a + b) / 2.0));
        System.out.println("Abs(-10): " + Math.abs(-10));
    }
}
