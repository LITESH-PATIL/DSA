package dsa_java.bitmanipulation;

public class setIthbit {
    public static int setIthBit(int n,int i){
        int bitmask = 1<<i;
        return n | bitmask;
    }
    public static void main(String[] args) {
        System.out.println(setIthBit(10, 2));
    }
}

