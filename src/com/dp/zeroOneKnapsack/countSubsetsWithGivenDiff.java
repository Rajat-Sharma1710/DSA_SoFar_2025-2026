package com.dp.zeroOneKnapsack;

public class countSubsetsWithGivenDiff {
    public static void main(String[] args) {
        int[] arr = {5, 2 ,6, 4};
        int diff = 3;
        int sum = getSum(arr, arr.length);
        int tar = (sum + diff) / 2;
        if((sum + diff) % 2 == 1) System.out.println("No Subsets Possible!");
        else
            System.out.println(countSubsets(arr, arr.length, tar));
    }

    private static int getSum(int[] arr, int n){
        int sum = 0;
        for(int ele: arr){
            sum += ele;
        }

        return sum;
    }

    private static int countSubsets(int[] arr, int n, int tar){
        int[][] dp = new int[n + 1][tar + 1];
        dp[0][0] = 1;

        for(int i = 1; i < n + 1; i++){
            for(int j = 0; j < tar + 1; j++){

                if(arr[i - 1] <= j){
                    dp[i][j] = dp[i - 1][j] + dp[i - 1][j - arr[i - 1]];
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
        return dp[n][tar];
    }
}
