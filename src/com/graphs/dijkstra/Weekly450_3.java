package com.graphs.dijkstra;

import java.util.*;

public class Weekly450_3 {
    static int[] x = {0, -1, 0, 1};
    static int[] y = {-1, 0, 1, 0};
    public static void main(String[] args) {
        String[] matrix = {"..C.", "C.A."};
        int res = minMoves(matrix);
        System.out.println(res);
    }

    public static int minMoves(String[] matrix) {
        int n = matrix.length;
        int m = matrix[0].length();

        int[][] dis = new int[n][m];
        for(int i = 0; i < n; i++) {
            Arrays.fill(dis[i], Integer.MAX_VALUE);
        }

        int[][] grid = convert(matrix);

        PriorityQueue<int[]> que = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        int moves = 0;

        boolean[][] vis = new boolean[n][m];
        que.add(new int[]{0, 0, 0});
        dis[0][0] = 0;
        vis[0][0] = true;

        while(!que.isEmpty()) {
            int[] rem = que.poll();
            int move = rem[0];
            if(rem[1] == n - 1 && rem[2] == m - 1) return move;

            // This should comes first otherwise will increase the dis
            if(grid[rem[1]][rem[2]] > 0) {
                /* we have to run this from start because,
                   if there exists a letter previously which only is the entry
                   point to the destination,
                   eg. {"..C.", "C.A."}
                 */
                for(int i = 0; i < n; i++) {
                    for(int j = 0; j < m; j++) {
                        if(i == rem[1] && j == rem[2]) continue;
                        if(vis[i][j] && dis[i][j] < move) continue;
                        if(grid[i][j] == grid[rem[1]][rem[2]]) {
                            dis[i][j] = move;
                            vis[i][j] = true;
                            que.add(new int[]{move, i, j});
                        }
                    }
                }
            }


            for(int k = 0; k < 4; k++) {
                int newX = x[k] + rem[1];
                int newY = y[k] + rem[2];
                if(isValid(dis, grid, newX, newY, move)) {
                    dis[newX][newY] = move + 1;
                    if(newX == n - 1 && newY == m - 1) return dis[newX][newY];
                    vis[newX][newY] = true;
                    que.add(new int[]{move + 1, newX, newY});
                }
            }

//            if(grid[rem[1]][rem[2]] > 0) {
//                for(int i = 0; i < n; i++) {
//                    for(int j = 0; j < m; j++) {
//                        if(i == rem[1] && j == rem[2]) continue;
//                        if(grid[i][j] == grid[rem[1]][rem[2]] && dis[i][j] >= move) {
//                            dis[i][j] = move;
//                            vis[i][j] = true;
//                            que.add(new int[]{move, i, j});
//                        }
//                    }
//                }
//            }
        }
        return -1;
    }

    private static boolean isValid(int[][] dis, int[][] grid, int x, int y, int move) {
        return x >= 0 && x < grid.length && y >= 0 && y < grid[0].length && grid[x][y] != -1 && (move + 1) < dis[x][y];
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
