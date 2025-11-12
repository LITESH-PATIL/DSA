package dsa_java.arraylist;

import java.util.*;
public class Swap {

    public static void swap(ArrayList <Integer> list,int idx1,int idx2){
        int temp = list.get(idx1);
        list.set(idx1, list.get(idx2));
        list.set(idx2, temp);
        System.out.println(list);
        
    }
    public static void main(String[] args) {
        
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(2);
        arr.add(5);
        arr.add(9);
        arr.add(3);
        arr.add(6);

        swap(arr, 1, 3);
    }
}

