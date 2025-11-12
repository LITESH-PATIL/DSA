package dsa_java._2darray;

public class OptimizedApproachDiagonalSum {
public static int diagonalSum(int matrix[][]){
        int sum = 0;

        for (int i = 0; i < matrix.length; i++) {
            sum += matrix[i][i];

            sum+= i != matrix.length-i-1?matrix[i][matrix.length-i-1]:0;

        }
        return sum;
    }
    public static void main(String[] args) {
        int matrix[][] = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        
        System.out.println(diagonalSum(matrix));
    }
}

