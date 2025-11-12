package dsa_java.arrays.different_approach_to_calculate_subarray_max_sum;


public class PrefixApproach {
    
    public static void MaxSum_Array(int[] arr) {
        int n = arr.length;
        int prefix[] = new int[n];
        int max = Integer.MIN_VALUE;
        int sum_subarray = 0;

        prefix[0] = arr[0];

        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i-1] + arr[i];
        }

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                sum_subarray = i == 0?prefix[j]:prefix[j] - prefix[i-1];
            }
            if (max < sum_subarray) {
                max = sum_subarray;
            }
        }
        System.out.println("Max: "+ max);
        
    }

    public static void main(String[] args) {
        int[] arr = {1, -2, 6, -1, 3};
        MaxSum_Array(arr);
    }
}



