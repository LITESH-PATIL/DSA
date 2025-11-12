package dsa_java.arrays.different_approach_to_calculate_subarray_max_sum;


public class BruteForceApproach {
    public static void printSubarrays(int[] arr) {
        int n = arr.length;
        int tsa = 0;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int sum_subarray = 0;
                for (int k = i; k <= j; k++) {
                    sum_subarray += arr[k];
                    System.out.print(arr[k] + " ");
                }
                System.out.print("== " + sum_subarray);
                if (min > sum_subarray) {
                    min = sum_subarray;
                }
                if (max < sum_subarray) {
                    max = sum_subarray;
                }
                tsa++;
                System.out.println();
            }
            System.out.println("");
        }
        System.out.println("Max : " + max + " Min : " + min);
        System.out.print("Total Subarray " + tsa);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        printSubarrays(arr);
    }
}

