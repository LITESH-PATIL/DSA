package dsa_java.z_gfg.array;

import java.util.*;

class Indexesofsubarray {
    static ArrayList<Integer> subarraySum(int[] arr, int target) {
        ArrayList<Integer> result = new ArrayList<>();
        int n = arr.length;
        
        for (int i = 0; i < n; i++) {
            int currentSum = 0;
            for (int j = i; j < n; j++) {
                currentSum += arr[j];
                if (currentSum == target) {
                    result.add(i + 1);
                    result.add(j + 1);
                    return result;
                }
                
                if (currentSum > target) {
                    break;
                }
            }
        }
        
        result.add(-1);
        return result;
    }
    public static void main(String[] args) {
    int[] arr1 = {1, 2, 3, 7, 5};
    System.out.println(Indexesofsubarray.subarraySum(arr1, 12)); // [2, 4]
    
    int[] arr2 = {1};
    System.out.println(Indexesofsubarray.subarraySum(arr2, 1));  // [1, 1]
    
    int[] arr3 = {4, 5, 6};
    System.out.println(Indexesofsubarray.subarraySum(arr3, 3));  // [-1]
}

}

