package dsa_java.backtracking;

public class TwoQueen {

    public static void placeQueen(char board[][], int row) {
        if (row == board.length) {
            printBoard(board);
            return;
        }
        for (int j = 0; j < board.length; j++) { // loop over all columns
            board[row][j] = 'Q';
            placeQueen(board, row + 1);
            board[row][j] = 'X'; // backtracking
        }

    }

    public static void printBoard(char arr[][]) {
        System.out.println("-------------Chessboard---------------");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String args[]) {
        int n = 2;
        char board[][] = new char[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = 'X';
            }
        }
        placeQueen(board, 0);
    }
}

