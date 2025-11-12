package dsa_java.backtracking;

public class GridwaysTrick {
    public static void gridWaysTrick(int n,int m){
        int w = fact((n-1)+(m-1));
        int w2 = fact(n-1)*fact(m-1);
        int totalWays = w/w2;
        System.out.print(totalWays);
    }
    public static int fact(int i){
        if(i < 1){
            return 1;
        }
        return i * fact(i-1);
    }

    public static void main(String[] args) {
        int n = 4,m = 4;
        gridWaysTrick(n, m);
        

    }
}

