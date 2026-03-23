package com.dp.dpStocksProblem.buyAndSell_III;

/*
    At every index if we are able to find -
    1. What could be the maximum Profit if I sell today or before
    2. What could be the maximum Profit if I buy today or in future

    Finding out these 2, will give us the maxProfit if we are using 2 transactions at most
 */
public class DpGood {
    public static void main(String[] args) {
        int[] arr = {3, 3, 5, 0, 0, 3, 1, 4};
        int ans = maxProfit(arr, arr.length);
        System.out.println();
        System.out.println(ans);
    }

    private static int maxProfit(int[] prices, int n){

        int[] dpMaxProfitIfSellBeforeOrCurrent = new int[n];
        dpMaxProfitIfSellBeforeOrCurrent[0] = 0;
        int maxSoFar = 0; // if buy and sell at first then profit is 0
        int leastBuySoFar = prices[0];
        for(int i = 1; i < n; i++){
            leastBuySoFar = Math.min(leastBuySoFar, prices[i]);

            maxSoFar = Math.max(maxSoFar, prices[i] - leastBuySoFar);
            dpMaxProfitIfSellBeforeOrCurrent[i] = maxSoFar;
        }

        maxSoFar = 0;
        int maxSellSoFar = prices[n - 1];
        int[] dpMaxProfitIfBuyCurrentOrFuture = new int[n];
        dpMaxProfitIfBuyCurrentOrFuture[n - 1] = 0;

        for(int i = n - 2; i >= 0; i--){
            maxSellSoFar = Math.max(maxSellSoFar, prices[i]);

            maxSoFar = Math.max(maxSoFar, maxSellSoFar - prices[i]);
            dpMaxProfitIfBuyCurrentOrFuture[i] = maxSoFar;
        }

        int ans = 0;
        for(int i = 0; i < n; i++){
            ans = Math.max(ans, dpMaxProfitIfBuyCurrentOrFuture[i]
                    + dpMaxProfitIfSellBeforeOrCurrent[i]);
        }
        return ans;
    }
}
