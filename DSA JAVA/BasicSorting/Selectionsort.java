package dsa_java.basicsorting;

import java.util.Arrays;

public class Selectionsort {
    
    public static void selectionSort(int arr[]){
        for (int i = 0; i < arr.length - 1; i++) {
            int minPos = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] > arr[minPos]) {
                    minPos = j;
                }
            }
            // Swap arr[i] and arr[minPos]
            int temp = arr[i];
            arr[i] = arr[minPos];
            arr[minPos] = temp;
        }
    }

    public static void main(String[] args) {
        int arr[] = {5, 4, 1, 3, 2};
        selectionSort(arr);
        System.out.print(Arrays.toString(arr));
    }
}
