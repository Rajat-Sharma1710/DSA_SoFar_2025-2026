package com.dp.zeroOneKnapsack.subSetSum;

public class TopDown {
    static boolean[][] dp;
    public static void main(String[] args) {
        int[] arr = {3, 34, 4, 12, 5, 2};
        int tar = 13;
        dp = new boolean[arr.length + 1][tar + 1];
        boolean ans = subSetSum(arr, tar);
        System.out.println(ans);
    }

    private static boolean subSetSum(int[] arr, int tar) {

        for(int i = 0; i < arr.length + 1; i++){
            for(int j = 0; j < tar + 1; j++){
                if(i == 0 && j == 0) dp[i][j] = true;
                else if(i == 0 || j == 0) dp[i][j] = false;
                else if(arr[i - 1] > j){
                    dp[i][j] = dp[i - 1][j];
                } else {
                    dp[i][j] = dp[i-1][j] || dp[i - 1][j - arr[i - 1]];
                }
            }
        }
        return dp[arr.length][tar];
    }
}
