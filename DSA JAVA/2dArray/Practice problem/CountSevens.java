package dsa_java._2darray.practice_problem;

public class CountSevens {
    public static void main(String[] args) {
        int[][] array = { {4,7,8},{8,8,7} };
        int count = 0;
        for(int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] == 7) {
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}
