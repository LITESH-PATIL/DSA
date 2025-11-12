package dsa_java._2darray;

import java.util.*;
public class Findelement {
    public static void findelement(int matrix[][], int key) {
        int row = matrix.length;
        int col = matrix[0].length;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {
                if(matrix[i][j] == key) {
                    System.out.println("Key found at: " + i + ", " + j);
                }
                if(matrix[i][j] > max) {
                    max = matrix[i][j];
                }
                if(matrix[i][j] < min) {
                    min = matrix[i][j];
                }
            }
        }
        System.out.println("Max element: " + max);
        System.out.println("Min element: " + min);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int row = 3;
        int col = 3;
        int matrix[][] = new int[row][col];
        for(int i = 0;i < row;i++){
            for(int j = 0;j < col;j++){
                matrix[i][j] = sc.nextInt();
            }
    }
    sc.close();
    findelement(matrix,2);
}
}
