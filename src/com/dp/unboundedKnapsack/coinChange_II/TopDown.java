package com.dp.unboundedKnapsack.coinChange_II;

public class TopDown {
    public static void main(String[] args) {
        int[] coins = {3, 2, 4};
        System.out.println(minCoins(coins, 7, coins.length));
    }

    private static int minCoins(int[] coins, int givenSum, int n) {
        int[][] dp = new int[n + 1][givenSum + 1];

        // 0 no of coins required to get 0 amount if we have coins in our plate
        for(int i = 0; i < dp.length; i++){
            dp[i][0] = 0;
        }

        // Infinite no of coins required to make any amount with no coins in our plate
        for(int j = 0; j < dp[0].length; j++){
            dp[0][j] = Integer.MAX_VALUE - 1;
        }

        for(int j = 1; j < dp[0].length; j++){
            dp[1][j] = (j % coins[0] == 0) ? j/coins[0] : Integer.MAX_VALUE - 1;
        }

        for(int i = 2; i < dp.length; i++){
            for(int j = 1; j < dp[0].length; j++){
                if(coins[i - 1] <= j){
                    dp[i][j] = Math.min(dp[i - 1][j], 1 + dp[i][j - coins[i - 1]]);
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
        return dp[n][givenSum] == (Integer.MAX_VALUE - 1) ? -1 : dp[n][givenSum] ;
    }
}
