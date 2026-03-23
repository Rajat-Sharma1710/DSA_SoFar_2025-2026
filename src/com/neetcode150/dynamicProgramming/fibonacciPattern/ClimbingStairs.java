package com.neetcode150.dynamicProgramming.fibonacciPattern;

public class ClimbingStairs {
    public static void main(String[] args) {
        int n = 3;
        int ans = findWays(0, n);
        System.out.println(ans);
    }

    private static int findWays(int sumSoFar, int n) {
        if(sumSoFar >= n) {
            if(sumSoFar == n) return 1;
            return 0;
        }
        return findWays(sumSoFar + 1, n) + findWays(sumSoFar + 2, n);
    }
}
