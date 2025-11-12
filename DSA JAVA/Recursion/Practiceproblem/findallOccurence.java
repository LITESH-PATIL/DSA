package dsa_java.recursion_java.practiceproblem;


public class findallOccurence {
    public static String allOccurence(int arr[], int key, String str, int i) {
        if (i == arr.length) {
            return str;
        }
        if (arr[i] == key) {
            str += i; // Store i+1 to avoid confusion with default 0
        }
        return allOccurence(arr, key, str, i + 1);
    }
    public static void main(String args[]) {
        int arr[] = {3, 2, 4, 5, 6, 2, 7, 2, 2};
        int key = 2;
        
        System.out.println(allOccurence(arr, key, " ", 0));
    }
}

