package com.dp.dpStocksProblem.buyAndSell_II;

public class TopDown {
    public static void main(String[] args) {
        int[] arr = {7, 1, 5, 3, 6, 4};
        // true here is can buy, false is cannot buyl
        int res = maxProfit(arr, arr.length);
        System.out.println(res);
    }

    private static int maxProfit(int[] arr, int len){
        int[][] dp = new int[len + 1][2];
        // dp[0][0] tells maxProfit to make if we cannot buy at this indx
        dp[len][0] = 0; // cannotBut
        dp[len][1] = 0; // canBuy

        for(int i = len - 1; i >= 0; i--){
            // cannotBuy Max(if sell then sell + nextBuy, if not then next Sell)
            dp[i][0] = Math.max(arr[i] + dp[i + 1][1], dp[i + 1][0]);

            // canBuy Max(if buy then -buy + nextSell, if not then next Buy)
            dp[i][1] = Math.max(-arr[i] + dp[i + 1][0], dp[i + 1][1]);
        }
        return (dp[0][1]);
    }
}
