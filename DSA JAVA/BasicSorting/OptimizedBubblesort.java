package dsa_java.basicsorting;

import java.util.Arrays;

public class OptimizedBubblesort {

    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false; // Reset the flag for each pass
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap elements
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true; // Mark that a swap occurred
                }
            }

            // If no two elements were swapped in the inner loop,
            // then the array is sorted, and we can break
            if (!swapped) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr1 = {64, 34, 25, 12, 22, 11, 90}; // Unsorted array
        System.out.println("Original Array 1: " + Arrays.toString(arr1));
        bubbleSort(arr1);
        System.out.println("Sorted Array 1 (O(n^2)): " + Arrays.toString(arr1));

        int[] arr2 = {1, 2, 3, 4, 5, 6, 7}; // Already sorted array
        System.out.println("\nOriginal Array 2: " + Arrays.toString(arr2));
        bubbleSort(arr2); // This will exhibit O(n) behavior
        System.out.println("Sorted Array 2 (O(n)): " + Arrays.toString(arr2));

        int[] arr3 = {1, 3, 2, 4, 5}; // Nearly sorted array
        System.out.println("\nOriginal Array 3: " + Arrays.toString(arr3));
        bubbleSort(arr3); // This will also be faster than O(n^2)
        System.out.println("Sorted Array 3 (Nearly O(n)): " + Arrays.toString(arr3));
    }

    
}

