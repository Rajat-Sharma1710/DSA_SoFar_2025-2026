package com.neetcode150.dynamicProgramming.fibonacciPattern;

import java.util.Arrays;

public class HouseRobberII {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 1};
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        hrb1(nums, 0, dp, n);
        int first = dp[n - 2];
        System.out.println(first);
        dp = new int[n];
        Arrays.fill(dp, -1);
        hrb2(nums, 1, dp, n);
        System.out.println(Math.max(first, dp[n - 1]));
    }

    private static int hrb1(int[] nums, int indx, int[] dp, int n) {
        if(indx >= n - 1) {
            return 0;
        }
        if(dp[indx] != -1) {
            return dp[indx];
        }
        int robCurrent = nums[indx] + hrb1(nums, indx + 2, dp, n);
        int robNext = hrb1(nums, indx + 1, dp, n);
        return dp[indx] = Math.max(robCurrent, robNext);
    }

    private static int hrb2(int[] nums, int indx, int[] dp, int n) {
        if(indx >= n) {
            return 0;
        }
        if(dp[indx] != -1) {
            return dp[indx];
        }
        int robCurrent = nums[indx] + hrb2(nums, indx + 2, dp, n);
        int robNext = hrb2(nums, indx + 1, dp, n);
        return dp[indx] = Math.max(robCurrent, robNext);
    }
}
