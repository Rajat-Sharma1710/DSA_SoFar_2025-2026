package com.neetcode150.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NQueensAnotherWay {
    public static void main(String[] args) {
        List<List<String>> res = new ArrayList<>();
        int[] queens = new int[4]; // queens[i] = column of queen in row i
        solve(0, 4, queens, res);
        System.out.println(res);
    }

    private static boolean isSafe(int row, int col, int[] queens) {
        for (int i = 0; i < row; i++) {
            int qCol = queens[i];
            if (qCol == col || Math.abs(qCol - col) == row - i) {
                // Same column or same diagonal
                return false;
            }
        }
        return true;
    }

    private static void solve(int row, int n, int[] queens, List<List<String>> res) {
        if (row == n) {
            // Convert queens[] to board representation
            List<String> board = new ArrayList<>();
            for (int r = 0; r < n; r++) {
                char[] line = new char[n];
                Arrays.fill(line, '.');
                line[queens[r]] = 'Q';
                board.add(new String(line));
            }
            res.add(board);
            return;
        }

        for (int col = 0; col < n; col++) {
            if (isSafe(row, col, queens)) {
                queens[row] = col;
                solve(row + 1, n, queens, res);
            }
        }
    }
}
