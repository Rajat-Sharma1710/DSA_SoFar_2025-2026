package com.backtracking.leetcode;

public class PathWithMaxGold {
    static int[] x = {0, -1, 0, 1};
    static int[] y = {-1, 0, 1, 0};
    static int max = 0;
    public static void main(String[] args) {
        int[][] grid = {{0, 6, 0}, {5, 8, 7}, {0, 9, 0}};
        /*
        L U R D

            0 6 0
            5 8 7
            0 9 0

         */
        int m=grid.length;
        int n=grid[0].length;
//        int ans = 0;
        boolean[][] vis = new boolean[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]!=0){
                    vis[i][j] = true;
                    getGold(grid,i,j,vis, grid[i][j]);
                    vis[i][j] = false;
//                    ans = Math.max(ans, getGold(grid, i, j));
                }
            }
        }
        System.out.println(max);
    }

    /*
        Approach 1, we change the sum in the current frame that's why we
        need to undo to its previous value after recursive call
            L U R D

            0 6 0
            5 8 7
            0 9 0     */
    private static void getGold(int[][] grid, int i, int j, boolean[][] vis, int sum) {
        max = Math.max(max, sum);
        for(int k = 0; k < 4; k++) {
            int newX = i + x[k];
            int newY = j + y[k];
            if(isValid(grid, newX, newY, vis)) {
                vis[newX][newY] = true;
                sum += grid[newX][newY];
                getGold(grid, newX, newY, vis, sum);
                vis[newX][newY] = false;
                sum -= grid[newX][newY];
            }
        }
    }

    private static boolean isValid(int[][] grid, int x, int y, boolean[][] vis) {
        return x >= 0 && x < grid.length && y >= 0 && y < grid[0].length
                && grid[x][y] != 0 && !vis[x][y];
    }

    private static boolean isValid(int[][] grid, int x, int y) {
        return x >= 0 && x < grid.length && y >= 0 && y < grid[0].length
                && grid[x][y] != 0;
    }

    /*
        Approach 2,  don't need to reduce sum after recursive call, as we change
        the local copy and pass it in next recursive call

    */
    private static void dfs(int[][] grid, int i, int j, int sum, int m, int n){
        if(i<0 || j<0 || i>=m || j>=n || grid[i][j]==0){
            return ;
        }
        int curr=grid[i][j];
        sum+=grid[i][j];
        max=Math.max(max,sum);
        grid[i][j]=0;

        dfs(grid,i-1,j,sum,m,n);
        dfs(grid,i+1,j,sum,m,n);
        dfs(grid,i,j-1,sum,m,n);
        dfs(grid,i,j+1,sum,m,n);
        grid[i][j]=curr;
    }

    private static int getGold(int[][] grid, int i, int j) {
        if(!isValid(grid, i, j)) {
            return 0;
        }

        int max = 0;
        int curr = grid[i][j];
        grid[i][j] = 0;
        for(int k = 0; k < 4; k++) {
            int newX = i + x[k];
            int newY = j + y[k];
            max = Math.max(max, curr + getGold(grid, newX, newY));
        }
        grid[i][j] = curr;

        return max;
    }
}
