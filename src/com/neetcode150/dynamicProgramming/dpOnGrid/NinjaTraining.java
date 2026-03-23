package com.neetcode150.dynamicProgramming.dpOnGrid;

import java.util.Arrays;

public class NinjaTraining {
    public static void main(String[] args) {
        int[][] arr = {{1,2,5}, {3,1,1}, {3,3,3}};
        int d = arr.length;
        int[][] dp = new int[d][4];
        for(int[] a: dp) {
            Arrays.fill(a, -1);
        }
        maxPointsGenerate(arr, d, d - 1, 3, dp);
//        for (int[] ints : dp) {
//            for (int j = 0; j < 4; j++) {
//                System.out.print(ints[j] + " ");
//            }
//            System.out.println();
//        }
        System.out.println(dp[d - 1][3]);
    }

    private static int maxPointsGenerate(int[][] arr, int d, int day, int task, int[][] dp) {
        if(day == 0) {
            int max = 0;
            for(int i = 0; i < 3; i++) {
                if(task != i) {
                    max = Math.max(max, arr[0][i]);
                }
            }
            return max;
        }
        if(dp[day][task] != -1) return dp[day][task];
        int max = 0;
        for(int i = 0; i < 3; i++) {
            if(task != i) {
                max = Math.max(max, arr[day][i] + maxPointsGenerate(arr, d, day - 1, i, dp));
            }
        }
        dp[day][task] = max;
        return max;
    }
}
