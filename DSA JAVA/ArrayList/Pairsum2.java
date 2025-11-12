package dsa_java.arraylist;


import java.util.ArrayList;

public class Pairsum2 {
    
    public static boolean pairSum2(ArrayList<Integer> list,int target){
        int bp = 0;
        int n = list.size();
        for(int i = 0;i < n-1;i++){
            if(list.get(i) > list.get(i+1)){
                bp = i;
                break;
            }
        }
        int rp = bp;
        int lp = bp+1;

        while (lp != rp) {
            if (list.get(lp)+list.get(rp) == target) {
                return true;
            }
            if (list.get(lp)+list.get(rp) > target) {
                rp = (n+rp-1)%n;
            }
            else{
                lp = (lp+1)%n;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(11);
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);
        int target = 36;
        System.out.println(pairSum2(list, target));
    }
}

