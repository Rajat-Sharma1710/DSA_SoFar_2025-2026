package com.backtracking.leetcode;

import java.util.ArrayList;
import java.util.List;

public class NQueens2 {
    static int cnt = 0;
    public static void main(String[] args) {
        int n = 4;
        boolean[][] bool = new boolean[n][n];
//        int cnt = 0;
        func(n , 0, bool);

        System.out.println(cnt);
    }

    private static void func(int n, int row, boolean[][] bool){
        if(row == n){
            cnt++;
            return ;
        }
        for(int i = 0; i < n; i++){
            if(validPlace(n, row, i, bool)) {
                bool[row][i] = true;
                func(n, row + 1, bool);
                bool[row][i] = false;
            }
        }
    }

    private static boolean validPlace(int n, int row, int col, boolean[][] bool) {
        // Vertically up
        int tempRow = row-1;
        while(tempRow >=0){
            if(bool[tempRow--][col]){
                return false;
            }
        }
        // Upper left
        tempRow = row - 1;
        int tempCol = col - 1;
        while(tempRow >=0 && tempCol >=0){
            if(bool[tempRow--][tempCol--]){
                return false;
            }
        }
        // Upper right
        tempRow = row;
        tempCol = col;
        while(tempRow >=0 && tempCol<n){
            if(bool[tempRow--][tempCol++]){
                return false;
            }
        }

        return true;
    }
}
