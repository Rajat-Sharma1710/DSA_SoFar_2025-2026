package com.dp.unboundedKnapsack.LCS;

import java.util.Arrays;

public class Memiozation {
    static int[][] dp;
    public static void main(String[] args) {
        String x = "abcdghb";
        String y = "abedfhrb";
        dp = new int[x.length() + 1][y.length() + 1];
         for(int[] ar: dp)
            Arrays.fill(ar, -1);
        lcs(x, y, x.length(), y.length());
        System.out.println(dp[x.length()][y.length()]);
    }

    private static int lcs(String x, String y, int xIndx, int yIndx) {
        if(xIndx == 0 || yIndx == 0) {
            return dp[xIndx][yIndx] = 0;
        }
        if(dp[xIndx][yIndx] != -1) return dp[xIndx][yIndx];
        if(x.charAt(xIndx - 1) == y.charAt(yIndx - 1)){
            return dp[xIndx][yIndx] = 1 + lcs(x, y, xIndx - 1, yIndx - 1);
        } else {
            return dp[xIndx][yIndx] = Math.max(lcs(x, y, xIndx, yIndx - 1), lcs(x, y, xIndx - 1, yIndx));
        }
    }
}
