package com.neetcode150.dynamicProgramming.dpOnStrings;

import java.util.Arrays;

public class RegexMatching {
    public static void main(String[] args) {
        String s = "aab";
        String p = "c*a*b";

        int n = s.length();
        int m = p.length();
        int[][] dp = new int[n][m];
        for(int[] ar: dp) Arrays.fill(ar, 2);
        int ans = func(s, p, n - 1, m - 1, dp);
        System.out.println(ans);
    }

    private static int func(String s, String p, int n, int m, int[][] dp) {
        if(n == -1 || m == -1) {
            if(n == -1 && m == -1) return 1;
            else if(m == -1) return 0;
            else {
                if(m == 0) {
                    if(p.charAt(m) != '*' && p.charAt(m) != '.') return 0;
                    else return 1;
                }
                int cnt = 0;
                int star = 0;
                while(m >= 0) {
                    if(p.charAt(m) != '*' && p.charAt(m) != '.') {
                        cnt++;
                    } else if(p.charAt(m) == '*') {
                        star++;
                    }
                    if(cnt > 1) return 0;
                    m--;
                }
                if(cnt == 1 && star < 1) return 0;
                return 1;
            }
        }

        if(dp[n][m] != 2) return dp[n][m];
        if(s.charAt(n) == p.charAt(m)) {
            return dp[n][m] = func(s, p, n - 1, m - 1, dp);
        } else {
            if(p.charAt(m) == '.') {
                return dp[n][m] = func(s, p, n - 1, m - 1, dp);
            } else if(p.charAt(m) == '*') {
                if(m == 0) return 0;
                int fir = 0;
                int sec = 0;
                if(p.charAt(m - 1) == '.' || s.charAt(n) == p.charAt(m - 1)) {
                    fir = func(s, p, n - 1, m, dp);
                }
                sec = func(s, p, n, m - 2, dp);
                return dp[n][m] = fir | sec;
            } else {
                return dp[n][m] = 0;
            }
        }
    }
}
