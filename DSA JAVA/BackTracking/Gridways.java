package dsa_java.backtracking;

public class Gridways {
    
    public static int gridways(int i, int j,int n,int m){
        if(i == n-1 && j == m-1){
            return 1;
        }
        else if(i == n || j == m){
            return 0;
        }

        int w1 = gridways(i+1, j, n, m);
        int w2 = gridways(i, j+1, n, m);
        return w1+w2;
    }
    public static void main(String args[]){
        int n = 5, m = 20;
        System.out.print(gridways(0, 0, n, m));
        
    }
}

