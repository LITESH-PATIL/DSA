package dsa_java._2darray;

import java.util.*;

public class SetRowColumnZero {

    public static void setZero(int arr[][]){

        int r = arr.length;
        int c = arr[0].length;

        
        int[][] arr1 = new int[arr.length][];
        for (int i = 0; i < arr.length; i++) {
            arr1[i] = arr[i].clone();  // Deep copy each row
        }

        
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {

                if (arr1[i][j] == 0) {
                    // Set  row i to 0
                    for (int k = 0; k < c; k++) {
                        arr[i][k] = 0;
                    }

                    // Set column j to 0
                    for (int k = 0; k < r; k++) {
                        arr[k][j] = 0;
                    }
                }

            }
        }
    }
}

