package com.neetcode150.dynamicProgramming.dpOnStrings;

import java.util.*;

public class LCS {
    public static void main(String[] args) {
        String s1 = "abaaa";
        String s2 = "baabaca";
        int m = s1.length();
        int n = s2.length();
        int[][] dp = new int[m + 1][n + 1];

        for(int i = 0; i <= m; i++) {
            dp[i][0] = 0;
        }
        for(int j = 0; j <= n; j++) {
            dp[0][j] = 0;
        }

        for(int i = 1; i <= m; i++) {
            for(int j = 1; j <= n; j++) {
                if(s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        Set<String> set = new HashSet<>();
        char[] arr = new char[dp[m][n]];
        Arrays.fill(arr, '.');
        backTracking(dp, s1, s2, m, n, arr, arr.length - 1, set);

        List<String> list = new ArrayList<>(set);
        System.out.println(list);
    }

    private static void backTracking(int[][] dp, String s1, String s2, int i, int j,
                              char[] arr, int indx, Set<String> set) {
        if(i == 0 || j == 0) {
            String s = String.valueOf(arr);
            set.add(s);
            return;
        }

        if(s1.charAt(i - 1) == s2.charAt(j - 1)) {
            arr[indx] = s1.charAt(i - 1);
            backTracking(dp, s1, s2, i - 1, j - 1, arr, indx - 1, set);
            arr[indx] = '.';
        } else {
            if(dp[i - 1][j] > dp[i][j - 1]) {
                backTracking(dp, s1, s2, i - 1, j, arr, indx, set);
            } else if(dp[i][j - 1] > dp[i - 1][j]) {
                backTracking(dp, s1, s2, i, j - 1, arr, indx, set);
            } else {
                backTracking(dp, s1, s2, i - 1, j, arr, indx, set);
                backTracking(dp, s1, s2, i, j - 1, arr, indx, set);
            }
        }
    }
}
