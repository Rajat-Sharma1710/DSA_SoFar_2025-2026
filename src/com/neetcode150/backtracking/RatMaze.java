package com.neetcode150.backtracking;

import java.util.ArrayList;
import java.util.List;

public class RatMaze {
    static int[] xCoor = {1, 0, 0, -1};
    static int[] yCoor = {0, -1, 1, 0};

    static char[] pos = {'D', 'L', 'R', 'U'};
    public static void main(String[] args) {
        int[][] maze = {{1,1,1,0,1}, {1,0,1,1,1}, {0,0,1,1,1}, {1,0,0,1,1}, {1,0,0,0,1}};
        int n = maze.length;
        ArrayList<String> res = new ArrayList<>();
        boolean[][] vis = new boolean[n][n];
        if(maze[0][0] == 0 || maze[n - 1][n - 1] == 0) System.out.println("Empty");
        List<Character> list = new ArrayList<>();
        vis[0][0] = true;
        ratInAMaze(maze, vis, res, 0, 0, list, n);
        System.out.println(res);
    }

    private static void ratInAMaze(int[][] maze, boolean[][] vis, ArrayList<String> res,
                      int x, int y, List<Character> list, int n) {

        if(x == n - 1 && y == n - 1) {
            StringBuilder sb = new StringBuilder();
            for(char ch: list) sb.append(ch);

            res.add(sb.toString());
            return;
        }

        for(int i = 0; i < 4; i++) {
            int newX = x + xCoor[i];
            int newY = y + yCoor[i];
            if(isSafe(maze, vis, newX, newY, n)) {
                vis[newX][newY] = true;
                list.add(pos[i]);
                ratInAMaze(maze, vis, res, newX, newY, list, n);

                vis[newX][newY] = false;
                list.remove(list.size() - 1);
            }
        }
    }

    private static boolean isSafe(int[][] maze, boolean[][] vis, int x, int y, int n) {
        return x >= 0 && y >= 0 && x < n && y < n && !vis[x][y] && maze[x][y] == 1;
    }
}
