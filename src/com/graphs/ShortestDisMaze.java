package com.graphs;

import java.util.ArrayDeque;
import java.util.Queue;

public class ShortestDisMaze {
    static int[] x = {0, -1, 0, 1};
    static int[] y = {-1, 0, 1, 0};
    public static void main(String[] args) {
        int[][] grid = {{1, 1, 1, 1, 1},
                {1, 1, 1, 1, 1},
                {1, 1, 1, 1, 0},
                {1, 0, 1, 0, 1}};
        boolean[][] vis = new boolean[grid.length][grid[0].length];
        int[] dis = new int[2];
        dis[1] = Integer.MAX_VALUE;
        func(grid, 0, 0, new int[]{3,4}, dis, grid.length, grid[0].length, vis);
        System.out.println(dis[1]);
    }

        private static void func(int[][] grid, int x, int y, int[] des, int[] dis, int n, int m,
                                 boolean[][] vis) {
            if(x < 0 || x >= n || y < 0 || y >= m || grid[x][y] == 0 || vis[x][y]) {
                return;
            }
            if(x == des[0] && y == des[1]) {
                dis[1] = Math.min(dis[1], dis[0]);
                return;
            }
            vis[x][y] = true;
            dis[0] += 1;
            func(grid, x, y - 1, des, dis, n, m, vis);
            func(grid, x - 1, y, des, dis, n, m, vis);
            func(grid, x, y + 1, des, dis, n, m, vis);
            func(grid, x + 1, y, des, dis, n, m, vis);

            dis[0] -= 1;
            vis[x][y] = false;
        }
}
