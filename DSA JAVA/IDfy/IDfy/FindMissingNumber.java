package dsa_java.idfy.idfy;

public class FindMissingNumber {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 4, 5, 6}; // Example array with a missing number
        int n = numbers.length + 1; // Total numbers including the missing one
        int missingNumber = findMissingNumber(numbers, n);
        System.out.println("The missing number is: " + missingNumber);
    }

    public static int findMissingNumber(int[] numbers, int n) {
        int expectedSum = n * (n + 1) / 2; // Sum of first n natural numbers
        int actualSum = 0;

        for (int number : numbers) {
            actualSum += number; // Calculate the sum of the given numbers
        }

        return expectedSum - actualSum; // The difference is the missing number
    }
}
