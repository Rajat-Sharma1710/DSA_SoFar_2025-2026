package com.neetcode150.dynamicProgramming.dpOnGrid;

public class MinPathSum {
    public static void main(String[] args) {
        int[][] grid = {{0,1,1,1},{1,2,2,0},{1,0,1,2}};
        int n = grid.length;
        int m = grid[0].length;
        int res = findMinPathSum(grid, n, m, n - 1, m - 1);
        System.out.println(res);
    }

    private static int findMinPathSum(int[][] grid, int n, int m, int row, int col) {
        if(row == 0 && col == 0) return grid[0][0];
        if(row < 0 || col < 0) return Integer.MAX_VALUE;
        int left = findMinPathSum(grid, n, m, row, col - 1);
        int right = findMinPathSum(grid, n, m, row - 1, col);

        return Math.min(left, right) + grid[row][col];
    }
}
