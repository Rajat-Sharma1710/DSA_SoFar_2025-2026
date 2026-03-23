package com.neetcode150.backtracking;

public class WordSearch {
    static int[] xCoor = {1, 0, 0, -1};
    static int[] yCoor = {0, -1, 1, 0};
    public static void main(String[] args) {
        char[][] board = {{'C','A','A'}, {'A','A','A'},{'B','C','D'}};
        String word = "AAB";
        int n = board.length;
        int m = board[0].length;
        boolean res = recurseWordSearch(board, n, m, word);
        System.out.println(res);
    }

    private static boolean recurseWordSearch(char[][] board, int n, int m, String word) {
        boolean[][] vis = new boolean[n][m];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(board[i][j] == word.charAt(0)) {
                    vis[i][j] = true;
                    if(wordSearch(board, i, j, vis, word, 1)) return true;
                    vis[i][j] = false;
                }
            }
        }

        return false;
    }
    private static boolean wordSearch(char[][] board, int x, int y, boolean[][] vis,
                         String word, int indx) {
        if(indx == word.length()) {
            return true;
        }
        for(int i = 0; i < 4; i++) {
            int newX = x + xCoor[i];
            int newY = y + yCoor[i];
            if(isSafe(newX, newY, vis, board, word, indx)) {
                vis[newX][newY] = true;
                if(wordSearch(board, newX, newY, vis, word, indx + 1)) {
                    return true;
                }
                vis[newX][newY] = false;
            }
        }

        return false;
    }

    private static boolean isSafe(int x, int y, boolean[][] vis, char[][] board,
                           String word, int indx) {
        return x >= 0 && x < board.length && y >= 0 && y < board[0].length
                && !vis[x][y] && board[x][y] == word.charAt(indx);
    }
}
