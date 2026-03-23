package com.neetcode150.dynamicProgramming.dpOnGrid;

import java.util.Arrays;

public class Tab {
    public static void main(String[] args) {
        int[][] grid = {{0,1,1,1},{1,2,2,0},{1,0,1,2}};
        int m = grid.length;
        int n = grid[0].length;
        int k = 4;
        int[][] dp = new int[m][n];
        for(int[] ar: dp) Arrays.fill(ar, -1);
        int ans = maxScore(grid, m - 1, n - 1, 0, 0, k, dp);
        System.out.println(ans);
    }

    private static int maxScore(int[][] grid, int row, int col, int cost, int score, int k, int[][] dp) {
        if(row == 0 && col == 0) {
            if(cost + ((grid[0][0] == 2) ? 1 : grid[0][0]) <= k) {
                return dp[0][0] = score + grid[0][0];
            } else {
                return -1;
            }
        }
        if(row < 0 || col < 0 || cost + ((grid[row][col] == 2) ? 1 : grid[row][col]) > k) {
            return -1;
        }
        if(dp[row][col] != -1) return dp[row][col];
        int left = maxScore(grid, row, col - 1, cost + ((grid[row][col] == 2) ? 1 : grid[row][col]), score + grid[row][col], k, dp);
        int up = maxScore(grid, row - 1, col, cost + ((grid[row][col] == 2) ? 1 : grid[row][col]), score + grid[row][col], k, dp);

        return dp[row][col] = Math.max(left, up);
    }
}
