package com.neetcode150.dynamicProgramming.dpOnGrid.variableSourceDest;

import java.util.Arrays;

public class MinimumFallingPathSum {
    public static void main(String[] args) {
        int[][] matrix = {{2,1,3},{6,5,4},{7,8,9}};
        int n = matrix.length;
        int min = Integer.MAX_VALUE;
        int[][] dp = new int[n][n];
        for(int[] ar: dp) Arrays.fill(ar, -1);
        // multiple sources....
        for(int j = 0; j < n; j++) {
            minFallingPath(matrix, n, 0, j, dp);
            min = Math.min(min, dp[0][j]);
        }


        System.out.println(min);
    }

    private static int minFallingPath(int[][] matrix, int n, int i, int j, int[][] dp) {
        if(j < 0 || j >= n) return Integer.MAX_VALUE;
        if(i == n - 1) {
            return matrix[n - 1][j];
        }
        if(dp[i][j] != -1) return dp[i][j];
        int leftD = minFallingPath(matrix, n, i + 1, j - 1, dp);
        int sameLineDown = minFallingPath(matrix, n, i + 1, j, dp);
        int rightD = minFallingPath(matrix, n, i + 1, j + 1, dp);

        return dp[i][j] = matrix[i][j] + Math.min(leftD, Math.min(sameLineDown, rightD));
    }
}
