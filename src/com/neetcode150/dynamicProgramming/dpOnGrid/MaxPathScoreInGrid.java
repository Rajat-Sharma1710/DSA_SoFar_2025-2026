package com.neetcode150.dynamicProgramming.dpOnGrid;

public class MaxPathScoreInGrid {
    public static void main(String[] args) {
        int[][] grid = {{0,1,1,1},{1,2,2,0},{1,0,1,2}};
        int m = grid.length;
        int n = grid[0].length;
        int k = 4;
        int ans = maxScore(grid, m - 1, n - 1, 0, 0, k);
        System.out.println(ans);
    }

    private static int maxScore(int[][] grid, int row, int col, int cost, int score, int k) {
        if(row == 0 && col == 0) {
            if(cost + ((grid[0][0] == 2) ? 1 : grid[0][0]) <= k) {
                return score + grid[row][col];
            } else {
                return Integer.MIN_VALUE;
            }
        }
        if(row < 0 || col < 0 || cost + ((grid[row][col] == 2) ? 1 : grid[row][col]) > k) {
            return Integer.MIN_VALUE;
        }
        int left = maxScore(grid, row, col - 1, cost + ((grid[row][col] == 2) ? 1 : grid[row][col]), score + grid[row][col], k);
        int up = maxScore(grid, row - 1, col, cost + ((grid[row][col] == 2) ? 1 : grid[row][col]), score + grid[row][col], k);

        return Math.max(left, up);
    }
}
