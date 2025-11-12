package dsa_java.arrays.dsasheet;

public class BuyandSellstock {
    
    public static int Max_profit(int prices[]){
        int max_profit = Integer.MIN_VALUE;
        int buyprice = Integer.MAX_VALUE;

        for (int i = 0; i < prices.length; i++) {
            if (buyprice < prices[i]) {
                int profit = prices[i] - buyprice;
                max_profit = Math.max(max_profit, profit);
            }   
            else{
                buyprice = prices[i];
            }

        }
        return max_profit;

    }


    public static void main(String[] args) {
        int stock[] = {7, 1, 5, 3, 6, 4};
        System.out.print(Max_profit(stock));
}
}

