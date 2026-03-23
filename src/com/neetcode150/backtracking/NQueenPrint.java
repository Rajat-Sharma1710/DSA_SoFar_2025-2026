package com.neetcode150.backtracking;

import java.util.ArrayList;
import java.util.List;

public class NQueenPrint {
    public static void main(String[] args) {
        int n = 4;
        List<List<String>> res = new ArrayList<>();
        func(n, new ArrayList<>(), 0, res);
        System.out.println(res);
    }

    private static void func(int n, List<String> list, int x, List<List<String>> res) {
        if(x == n) {
            res.add(new ArrayList<>(list));
            return;
        }

        for(int col = 0; col < n; col++) {
            if(isSafe(n, x, col, list)) {
                StringBuilder sb = new StringBuilder();
                for(int i = 0; i < n; i++) sb.append('.');
                list.add(sb.toString());

                func(n, list, x + 1, res);

                list.remove(list.size() - 1);
            }
        }
    }

    private static boolean isSafe(int n, int row, int col, List<String> list) {
        if(row < 0 || row >= n || col < 0 || col >= n) return false;

        for(int i = 0; i < row; i++) {
            if(list.get(i).charAt(col) == 'Q') return false;
        }
        int i = row - 1, j = col + 1;
        while(i >= 0 && j < n) {
            if(list.get(i).charAt(j) == 'Q') return false;
            i--; j++;
        }

        i = row - 1;
        j = col - 1;
        while(i >= 0 && j >= 0) {
            if(list.get(i).charAt(j) == 'Q') return false;
            i--; j--;
        }

        return true;
    }
}
