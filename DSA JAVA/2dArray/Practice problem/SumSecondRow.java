package dsa_java._2darray.practice_problem;

public class SumSecondRow {
    public static void main(String[] args) {
        int[][] nums = { {1,4,9},{11,4,3},{2,2,3} };
        int sum = 0;
        int row = 1; // second row (index 1)
        for (int j = 0; j < nums[row].length; j++) {
            sum += nums[row][j];
        }
        System.out.println(sum);
    }
}
