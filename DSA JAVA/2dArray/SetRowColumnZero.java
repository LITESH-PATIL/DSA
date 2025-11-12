package dsa_java._2darray;

// 

import java.util.*;

public class SetRowColumnZero {

    public static void setZero(int[][] arr) {
        int r = arr.length;
        int c = arr[0].length;

        boolean[] row = new boolean[r];  // Track which rows need to be zero
        boolean[] col = new boolean[c];  // Track which cols need to be zero

        // First pass: mark the rows and columns that need to be zeroed
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (arr[i][j] == 0) {
                    row[i] = true;
                    col[j] = true;
                }
            }
        }

        // Second pass: set rows to zero
        for (int i = 0; i < r; i++) {
            if (row[i]) {
                for (int j = 0; j < c; j++) {
                    arr[i][j] = 0;
                }
            }
        }

        // Third pass: set columns to zero
        for (int j = 0; j < c; j++) {
            if (col[j]) {
                for (int i = 0; i < r; i++) {
                    arr[i][j] = 0;
                }
            }
        }
    }

    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3, 0},
            {5, 6, 7, 8},
            {9, 0, 11, 12},
            {13, 0, 15, 0}
        };
        
        setZero(arr);

        // Print the matrix
        for (int[] row : arr) {
            System.out.println(Arrays.toString(row));
        }
    }
}

