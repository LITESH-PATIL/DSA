package dsa_java.arrays.different_approach_to_calculate_subarray_max_sum;

public class KadanesAlgorithm {
    

    public static int kadaneAlg(int arr[]){
        int max_sum = Integer.MIN_VALUE;
        int current_sum = 0;

        for (int i = 0; i < arr.length; i++) {
            current_sum += arr[i];
            if (current_sum < 0) {
                current_sum = 0;
            }

            max_sum = Math.max(current_sum,max_sum);
            
        }
        return max_sum;
    }

    public static void main(String[] args) {
        int array[] = {-2, -3, 4, -1, -2, 1, 5, -3};
        System.out.print(kadaneAlg(array));
    }

}

