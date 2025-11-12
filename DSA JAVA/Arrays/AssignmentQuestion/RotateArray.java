package dsa_java.arrays.assignmentquestion;

import java.util.Scanner;

public class RotateArray {
    
    public static void rotatearray(int arr[], int k){
        int n = arr.length;
        k = k % n; // handle k > n
        for(int i = 0; i < k; i++){
            int first = arr[0];
            for(int j = 0; j < n - 1; j++){
                arr[j] = arr[j + 1];
            }
            arr[n - 1] = first;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        int arr[] = {0,1,2,4,5,6,7};
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        rotatearray(arr, k);
        sc.close();
    }
}

