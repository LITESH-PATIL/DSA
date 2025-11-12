package dsa_java.idfy.idfy;

public class FindMinMaxInArray {
    public static void main(String[] args) {
        int[] array = {3, 5, 1, 8, 2, -4, 7};
        int[] result = findMinMax(array);
        System.out.println("Minimum: " + result[0]);
        System.out.println("Maximum: " + result[1]);
    }

    public static int[] findMinMax(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }

        int min = array[0];
        int max = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
            if (array[i] > max) {
                max = array[i];
            }
        }

        return new int[]{min, max};
    }
}
