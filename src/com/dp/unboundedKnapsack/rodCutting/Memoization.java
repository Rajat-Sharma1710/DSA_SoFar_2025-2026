package com.dp.unboundedKnapsack.rodCutting;

import java.util.Arrays;

public class Memoization {
    static int[][] dp;
    public static void main(String[] args) {
        int[] prices = {3, 5, 8, 9, 10, 17, 17, 20};
        int n = 8;
        dp = new int[n + 1][n + 1];
        for(int[] ar: dp)
            Arrays.fill(ar, -1);
        int ans = maxProfit(prices, n, 1);
        System.out.println(ans);
    }

    private static int maxProfit(int[] prices, int len, int indxToCut){
        if(len <= 0){
            return 0;
        }
        if(indxToCut == prices.length){
            dp[indxToCut][indxToCut] = prices[indxToCut - 1];
        }
        if(dp[len][indxToCut] != -1) return dp[len][indxToCut];
        // System.out.println("Current Call with len " + len + " and indxToCut " + indxToCut);
        if(indxToCut <= len){
            dp[len][indxToCut] = Math.max(maxProfit(prices, len, indxToCut + 1),
                    prices[indxToCut - 1] + maxProfit(prices, len - indxToCut, indxToCut));
            return dp[len][indxToCut];
        } else {
            return 0;
        }
    }
}
