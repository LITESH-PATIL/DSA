package dsa_java.bitmanipulation;

public class getIthBit {
    public static int getithBit(int n,int i){
        int bitmask = 1<<i;
        if((n & bitmask) == 0){
            return 0;
        }
        else{
            return 1;
        }
    }
    
    public static void main(String[] args) {
        System.out.println(getithBit(10,3));
        System.out.println(getithBit(10, 2));
    }
}

