package com.neetcode150.dynamicProgramming.fibonacciPattern;

public class MaximumSumValue {
    public static void main(String[] args) {
        int[] arr = {3,2,1}; // {3,2,1}
        int b = 1, c = -10, d = 3; // 1, -10, 3
        int n = arr.length;

        int[] leftMax = new int[n];
        leftMax[0] = arr[0] * b;
        for(int i = 1; i < n; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], arr[i]*b);
        }

        int[] rightMax = new int[n];
        rightMax[n - 1] = arr[n - 1] * d;
        for(int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], arr[i]*d);
        }

        int res = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++) {
            res = Math.max(res, leftMax[i] + rightMax[i] + arr[i]*c);
        }

        System.out.println(res);
    }
}
