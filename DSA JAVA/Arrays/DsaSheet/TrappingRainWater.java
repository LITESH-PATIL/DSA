package dsa_java.arrays.dsasheet;

public class TrappingRainWater {
    

    public static int Calculate_water(int height[]){
        int n = height.length;
        int waterlevel = 0 ;
        int left_maxBoundary[] = new int[n];
        int right_maxBoundary[] = new int[n];

        left_maxBoundary[0] = height[0];
        right_maxBoundary[n-1] = height[n-1];
        
        for (int i = 1; i < n; i++) {
            left_maxBoundary[i] = Math.max(height[i],left_maxBoundary[i-1]);
        }

        for (int i = n-2; i >= 0; i--) {
            right_maxBoundary[i] = Math.max(height[i],right_maxBoundary[i+1]);
        }

        int trappedwater = 0;
        for (int i = 0; i < n; i++) {
            
            waterlevel = Math.min(right_maxBoundary[i],left_maxBoundary[i]);
            trappedwater += (waterlevel - height[i]);
        }
        return trappedwater;
    }


    public static void main(String[] args) {
        int array[] = {4, 2, 0, 6, 3, 2, 5};
        System.out.print(Calculate_water(array));
    }
}

