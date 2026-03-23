package com.dp.zeroOneKnapsack.zeroOne;

public class TopDownKnapsack {
    public static void main(String[] args) {
        int[] we = {1, 3, 4, 5};
        int[] val = {1, 4, 5, 7};
        int tar = 7;
        int[][] dp = new int[val.length + 1][tar + 1];
        int ans = knapsack(we, val, tar, dp);
        System.out.println(ans);
    }

    private static int knapsack(int[] we, int[] val, int tar, int[][] dp){

        for(int i = 0; i < val.length + 1; i++){ // i is ith weight or value
            for(int j = 0; j < tar + 1; j++){ // j is target
                if(i == 0 || j == 0){
                    dp[i][j] = 0;
                } else if(we[i - 1] <= j){
                    dp[i][j] = Math.max(dp[i-1][j-we[i - 1]] + val[i - 1], dp[i-1][j]);
                } else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[val.length][tar];
    }
}
