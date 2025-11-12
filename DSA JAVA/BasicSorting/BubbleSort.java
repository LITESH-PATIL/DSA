package BasicSorting;

public class BubbleSort {

    public static void bubblesort(int arr[]){
        int turn = arr.length - 1;
        for (int i = 0; i < turn; i++) {
            

            for (int j = 0; j < arr.length - 1 - i; j++) {
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
            
        }
        
       

    }
    public static void print(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
         System.out.print(arr[i]);
     }
    }
    public static void main(String[] args) {
     int array[] = {5,4,1,3,2};

     bubblesort(array);
     print(array);
     
     
    }
}
