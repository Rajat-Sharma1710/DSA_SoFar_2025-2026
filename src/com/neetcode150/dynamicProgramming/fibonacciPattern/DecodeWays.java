package com.neetcode150.dynamicProgramming.fibonacciPattern;

import java.util.Arrays;

public class DecodeWays {
    public static void main(String[] args) {
        String s = "226";
        int n = s.length();
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        int ans = func(s, n, 0, dp);
        System.out.println(ans);
    }

    private static int func(String s, int n, int indx, int[] dp) {
        if(indx == n) {
            return 1;
        }
        int num = Integer.parseInt(s.substring(indx, indx + 1));
        if(num == 0) return 0;
        if(dp[indx] != -1) return dp[indx];
        int takeOne = func(s, n, indx + 1, dp);
        int takeTwo = 0;
        if(indx < n - 1) {
            num = Integer.parseInt(s.substring(indx, indx + 2));
            if (num <= 26) {
                takeTwo = func(s, n, indx + 2, dp);
            }
        }

        return dp[indx] = takeTwo + takeOne;
    }
}
