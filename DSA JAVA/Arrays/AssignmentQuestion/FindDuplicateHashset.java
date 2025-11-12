package dsa_java.arrays.assignmentquestion;


import java.util.HashSet;

public class FindDuplicateHashset {
    public static boolean Duplicates(int arr[]) {
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            if(set.contains(arr[i])){
                return true;
            }
            else{
                set.add(arr[i]);
            }
        }
        return false;
}

    public static void main(String[] args) {
        int arr[] = {1, 1, 1, 3, 3, 4, 3, 2, 4, 2};
        int arr1[] = {1, 2, 3, 4};
        System.out.println(Duplicates(arr));
        System.out.println(Duplicates(arr1));
        
    }


}

