package com.allTypes;

import java.util.*;

public class Contest {
    static int[] x = {0, -1, 0, 1};
    static int[] y = {-1, 0, 1, 0};
    public static void main(String[] args) {
        String[] matrix = {"..G","C.D",".EE"};
        int ans = minMoves(matrix);
        System.out.println(ans);
    }

    public static int minMoves(String[] matrix) {
        int n = matrix.length;
        int m = matrix[0].length();
        int[][] dis = new int[n][m];
        for(int i = 0; i < n; i++) {
            Arrays.fill(dis[i], Integer.MAX_VALUE);
        }

        int[][] grid = convert(matrix);
        /*
            Instead of looping the matrix again and again to find all indices
            where this character is present,
            we'll store all the indices of each character beforehand
        */

        List<int[]>[] arr = new List[26];
        for(int i = 0; i < 26; i++) arr[i] = new ArrayList<>();

        for(int i = 0; i < matrix.length; i++) {
        char[] ch = matrix[i].toCharArray();
        for(int j = 0; j < ch.length; j++) {
            int ascii = ch[j] - 'A';
            if(ascii >= 0 && ascii <= 25) {
                arr[ascii].add(new int[]{i, j});
            }
        }
    }
    PriorityQueue<int[]> que = new PriorityQueue<>((a, b) -> a[0] - b[0]);

    boolean[][] vis = new boolean[n][m];
        que.add(new int[]{0, 0, 0});
    dis[0][0] = 0;
    vis[0][0] = true;

        while(!que.isEmpty()) {
        int[] rem = que.poll();
        int move = rem[0];
        if(rem[1] == n - 1 && rem[2] == m - 1) return move;
        int val = grid[rem[1]][rem[2]];
        if(val > 0) {

            for(int[] coor: arr[val - 1]){
                if(vis[coor[0]][coor[1]]) {
                    if(dis[coor[0]][coor[1]] > move) {
                        dis[coor[0]][coor[1]] = move;
                        que.add(new int[]{move, coor[0], coor[1]});
                    }
                } else {
                    dis[coor[0]][coor[1]] = move;
                    vis[coor[0]][coor[1]] = true;
                    que.add(new int[]{move, coor[0], coor[1]});
                }
            }
        }

        for(int k = 0; k < 4; k++) {
            int newX = x[k] + rem[1];
            int newY = y[k] + rem[2];
            if(isValid(dis, grid, newX, newY, move, vis)) {
                dis[newX][newY] = move + 1;
                // if(newX == n - 1 && newY == m - 1) return dis[newX][newY];
                vis[newX][newY] = true;
                que.add(new int[]{move + 1, newX, newY});
            }
        }
    }
        return -1;
    }

    private static boolean isValid(int[][] dis, int[][] grid, int x, int y, int move, boolean vis[][]) {
        return x >= 0 && x < grid.length && y >= 0 && y < grid[0].length && grid[x][y] != -1 && (move + 1) < dis[x][y]
                && !vis[x][y];
    }

    private static int[][] convert(String[] matrix) {
        int n = matrix.length;
        int m = matrix[0].length();
        int[][] arr = new int[n][m];

        for(int i = 0; i < n; i++) {
            char[] ch = matrix[i].toCharArray();
            for(int j = 0; j < ch.length; j++) {
                if(ch[j] == '.') {
                    arr[i][j] = 0;
                } else if(ch[j] == '#') {
                    arr[i][j] = -1;
                } else {
                    arr[i][j] = (ch[j] - 'A') + 1;
                }
            }
        }
        return arr;
    }
}