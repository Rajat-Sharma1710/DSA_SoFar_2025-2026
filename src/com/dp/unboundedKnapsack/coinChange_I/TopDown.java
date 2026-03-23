package com.dp.unboundedKnapsack.coinChange_I;

public class TopDown {
    public static void main(String[] args) {
        int[] coins = {1, 2, 3};
        int sum = 5;

        System.out.println(totalWays(coins, sum, coins.length));
    }

    private static long totalWays(int[] coins, int givenSum, int n) {
        long[][] dp = new long[n + 1][givenSum + 1];

        for(int i = 0; i < n + 1; i++){
            for(int j = 0; j < givenSum + 1; j++){
                if(i == 0 && j == 0){
                    dp[i][j] = 1;
                } else if(j == 0){
                    dp[i][j] = 1;
                } else if(i == 0){
                    dp[i][j] = 0;
                }else {
                    if(coins[i - 1] > j){
                        dp[i][j] = dp[i - 1][j];
                    } else {
                        dp[i][j] = dp[i - 1][j] + dp[i][j - coins[i - 1]];
                    }
                }
            }
        }

//        for(int i = 0; i < dp.length; i++){
//            for(int j = 0; j < dp[0].length; j++){
//                System.out.print(dp[i][j] + " ");
//            }
//            System.out.println();
//        }
        return dp[n][givenSum];
    }
}
