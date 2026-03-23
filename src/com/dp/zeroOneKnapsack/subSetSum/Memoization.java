package com.dp.zeroOneKnapsack.subSetSum;

import java.util.Arrays;

public class Memoization {
    static int[][] dp;
    public static void main(String[] args) {
        int[] arr = {3, 34, 4, 12, 5, 2};
        int tar = 14;
        dp = new int[arr.length + 1][tar + 1];
        for(int[] ar: dp)
            Arrays.fill(ar, -1);
        boolean ans = subSetSum(arr, tar, 0);
        System.out.println(ans);
    }

    private static boolean subSetSum(int[] arr, int tar, int indx){
        if(indx == arr.length){
            return tar == 0;
        }
        if(tar < 0){
            return false;
        }
        if(dp[indx][tar] != -1){
            return dp[indx][tar] == 1;
        }

        if(arr[indx] > tar){
            boolean part1 = subSetSum(arr, tar, indx + 1);
            dp[indx][tar] = part1 ? 1 : 0;
            return part1;
        } else {
            boolean part2 = subSetSum(arr, tar, indx + 1) ||
                    subSetSum(arr, tar - arr[indx], indx + 1);
            dp[indx][tar] = part2 ? 1: 0;
            return part2;
        }
    }
}
