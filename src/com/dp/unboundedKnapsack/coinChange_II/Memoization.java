package com.dp.unboundedKnapsack.coinChange_II;

import java.util.Arrays;

public class Memoization {
    static int[][] dp;
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        int tar = 7;
        dp = new int[arr.length][tar + 1];
        for(int[] ar: dp)
            Arrays.fill(ar, -1);
        minCoins(arr, tar, arr.length - 1);
        System.out.println(dp[arr.length - 1][tar]);
    }

    private static int minCoins(int[] coins, int givenSum, int indx){
        if(indx == 0){
            if(givenSum % coins[indx] == 0) {
                dp[indx][givenSum] = givenSum/coins[indx];
            }
            else dp[indx][givenSum] = Integer.MAX_VALUE - 1;
            return dp[indx][givenSum];
        }
        if(dp[indx][givenSum] != -1) return dp[indx][givenSum];
        int notTake = minCoins(coins, givenSum, indx - 1);
        int take = Integer.MAX_VALUE - 1;
        if(coins[indx] <= givenSum){
            take = 1 + minCoins(coins, givenSum - coins[indx], indx);
        }
        dp[indx][givenSum] = Math.min(notTake, take);
        return dp[indx][givenSum];
    }
}
