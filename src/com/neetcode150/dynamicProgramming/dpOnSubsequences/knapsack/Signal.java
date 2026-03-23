package com.neetcode150.dynamicProgramming.dpOnSubsequences.knapsack;

import java.util.Arrays;

public class Signal {
    public static void main(String[] args) {
        int a = 3;
        int[] dp = new int[a];
        Arrays.fill(dp, -1);
        int ans = totalWays(a - 1, false, dp) +
                totalWays(a - 1, true, dp);
        System.out.println(ans);
    }

    private static int totalWays(int n, boolean takenPrev, int[] dp) {
        if(n == 0) {
            return 1;
        }
        if(dp[n] != -1) return dp[n];
        int taken = 0, notTaken = 0;
        if(takenPrev) {
            notTaken = totalWays(n - 1, false, dp);
        } else {
            notTaken = totalWays(n - 1, false, dp);
            taken = totalWays(n - 1, true, dp);
        }

        return dp[n] = taken + notTaken;
    }
}
