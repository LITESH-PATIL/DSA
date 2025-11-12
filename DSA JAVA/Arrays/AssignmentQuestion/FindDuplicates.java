package dsa_java.arrays.assignmentquestion;

public class FindDuplicates {
    
    public static boolean Duplicates(int arr[]) {
        for(int i = 0;i < arr.length;i++){
            for(int j = i+1;j < arr.length;j++){
                if(arr[i] == arr[j]){
                    return true;
                }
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

