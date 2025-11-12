package Arrays;

public class ReverseArray {
    
    public static void reverseArray(int n[]){
        int first = 0;
        int last = n.length -1;
        while(first < last){
            int temp = n[last];
            n[last] = n[first];
            n[first] = temp;
            first++;
            last--;
        }
        
    }
    public static void main(String[] args){
        int array[] = {1,2,3,4,5,6,7,8,9};
        reverseArray(array);
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]+" ");
        }
    }
}
