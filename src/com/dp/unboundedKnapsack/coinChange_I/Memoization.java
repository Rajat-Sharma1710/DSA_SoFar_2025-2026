package com.dp.unboundedKnapsack.coinChange_I;

public class Memoization {
    static int[][] dp;
    public static void main(String[] args) {
        int[] coins = {1, 2, 3};
        dp = new int[coins.length + 1][6];
        int ans = totalWays(coins, 5, 0, 0);
        System.out.println(ans);
    }

    private static int totalWays(int[] coins, int givenSum, int sumSoFar, int indx) {
        if(sumSoFar >= givenSum){
            if(sumSoFar == givenSum) {
                dp[indx][sumSoFar] = 1;
                return 1;
            }else return 0;
        }
        if(indx == coins.length) return dp[indx][sumSoFar];

        return dp[indx][sumSoFar] = totalWays(coins, givenSum, sumSoFar + coins[indx], indx)
                + totalWays(coins, givenSum, sumSoFar, indx + 1);
    }
}
