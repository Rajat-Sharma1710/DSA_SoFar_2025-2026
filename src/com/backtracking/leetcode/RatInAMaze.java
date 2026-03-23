package com.backtracking.leetcode;

import java.util.ArrayList;
import java.util.List;

public class RatInAMaze {
    public static void main(String[] args) {
        int[][] maze = {{1, 0, 0, 0}, {1, 1, 0, 1}, {1, 1, 0, 0}, {0, 1, 1, 1}};
        if(maze[0][0] == 0){
            System.out.println("Not Possible!");
        }
        boolean[][] path = new boolean[4][4];
        List<String> ans = new ArrayList<>();
        int[] rows = {1, 0, 0, -1};
        int[] cols = {0, -1, 1, 0};
        char[] pos = {'D', 'L', 'R', 'U'};
        func(maze, maze.length, rows, cols, new String(), 0, 0, pos, ans, path);

        System.out.println(ans);
    }

    private static void func(int[][] maze, int length, int[] rows, int[] cols, String s,
                             int row, int col, char[] pos, List<String> ans, boolean[][] path) {
        if(row == length - 1 && col == length - 1){
            ans.add(new String(s));
            return;
        }

        for(int i = 0; i<4; i++){
            int newRow = row + rows[i];
            int newCol = col + cols[i];
            if(isValid(newRow, newCol, maze, path)){
                path[row][col] = true;
                func(maze, length, rows, cols, s + pos[i], newRow, newCol, pos, ans, path);
                path[row][col] = false;
            }
        }
        return;
    }

    private static boolean isValid(int newRow, int newCol, int[][] maze, boolean[][] path) {
        if(newRow < 0 || newCol < 0 || newRow >= maze.length || newCol >= maze.length ||
            maze[newRow][newCol] == 0 || path[newRow][newCol]){
            return false;
        }
        return true;
    }
}
