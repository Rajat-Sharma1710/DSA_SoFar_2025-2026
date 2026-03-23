package com.backtracking.leetcode;

public class Sudoku {
    public static void main(String[] args) {
        String[][] board = {{"5","3",".",".","7",".",".",".","."},
                {"6",".",".","1","9","5",".",".","."},
                {".","9","8",".",".",".",".","6","."},
                {"8",".",".",".","6",".",".",".","3"},
                {"4",".",".","8",".","3",".",".","1"},
                {"7",".",".",".","2",".",".",".","6"},
                {".","6",".",".",".",".","2","8","."},
                {".",".",".","4","1","9",".",".","5"},
                {".",".",".",".","8",".",".","7","9"}};

        func(board);
        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++) {
                System.out.print(board[i][j] + ",");
            }
            System.out.println();
        }
    }

    private static boolean func(String[][] board) {
        for(int i = 0; i < 9; i++) {
            for(int j = 0; j < 9; j++) {
                if(board[i][j].equals(".")) {
                    for(int k = 1; k <= 9; k++) {
                        if(goodToPlace(board, i, j, k)) {
                            board[i][j] = Integer.toString(k);
                            if(func(board)) return true;
                            board[i][j] = ".";
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean goodToPlace(String[][] board, int i, int j, int k) {
        for(int row = 0; row < 9; row++) {
            if(board[row][j].equals(Integer.toString(k))) return false;
        }

        for(int col = 0; col < 9; col++) {
            if(board[i][col].equals(Integer.toString(k))) return false;
        }

        int rowStart = (i / 3) * 3;
        int colStart = (j / 3) * 3;

        for(int m = rowStart; m < rowStart + 3; m++) {
            for(int n = colStart; n < colStart + 3; n++) {
                if(board[m][n].equals(Integer.toString(k))) return false;
            }
        }

        return true;
    }
}
