package dsa_java.backtracking;

public class Sudoku {

    public static boolean isSafe(int mat[][],int row,int col,int digit){

        //column
        for(int i = 0;i <= 8;i++){
            if(mat[i][col] == digit){
                return false;
            }
        }
        //column
        for(int i = 0;i <= 8;i++){
            if(mat[row][i] == digit){
                return false;
            }
        }

        //grid
        int sr = (row/3)*3;
        int sc = (col/3)*3;

        for(int i = sr;i < sr+3;i++){
            for (int j = sc; j < sc+3; j++) {
                if(mat[i][j] == digit){
                    return false;
                }
            }
        }




        return true;
    }

    public static boolean sudokuSolver(int mat[][],int row,int col){

        if (row == 9) {
            return true;
        }
        

        int nextRow = row;
        int nextCol = col + 1;
        if(nextCol == 9){
            nextRow = row+1;
            nextCol = 0;
        }

        if(mat[row][col] != 0){
            return sudokuSolver(mat, nextRow, nextCol);
        }
        for(int digit = 1;digit <= 9;digit++){
            if(isSafe(mat,row,col,digit)){
                mat[row][col] = digit;
                if (sudokuSolver(mat, nextRow, nextCol)) {
                    return true;
                }
                mat[row][col] = 0;
            }

        }
        return false;

    }

    public static void printSudoku(int mat[][]){
        System.out.println("---------------Sudoku----------------");
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        int[][] mat = {
            {3, 0, 6, 5, 0, 8, 4, 0, 0},
            {5, 2, 0, 0, 0, 0, 0, 0, 0},
            {0, 8, 7, 0, 0, 0, 0, 3, 1},
            {0, 0, 3, 0, 1, 0, 0, 8, 0},
            {9, 0, 0, 8, 6, 3, 0, 0, 5},
            {0, 5, 0, 0, 9, 0, 6, 0, 0},
            {1, 3, 0, 0, 0, 0, 2, 5, 0},
            {0, 0, 0, 0, 0, 0, 0, 7, 4},
            {0, 0, 5, 2, 0, 6, 3, 0, 0}
        };
        if(sudokuSolver(mat, 0, 0)) {
            printSudoku(mat);
        }
        else{
            System.out.println("Solution not exists");
        }

    }
}

