package com.dp.zeroOneKnapsack.zeroOne;

public class MemoizationKnapsack {
    static int[][] dp;
    public static void main(String[] args) {
        int[] wei = {1, 3, 4, 5};
        int[] val = {1, 4, 5, 7};
        dp = new int[val.length + 1][8];

        System.out.println(knapsack(wei, val, 7, val.length - 1));
    }

    private static int knapsack(int[] we, int[]val, int cap, int weightsSize){
        if(cap <=0 || weightsSize <= 0){
            return 0;
        }
        if(dp[weightsSize][cap] != 0) return dp[weightsSize][cap];
        if(we[weightsSize] <= cap){
            dp[weightsSize][cap] = Math.max(val[weightsSize] + knapsack(we, val, cap - we[weightsSize], weightsSize - 1),
                    knapsack(we, val, cap, weightsSize - 1));
        } else {
            dp[weightsSize][cap] = knapsack(we, val, cap, weightsSize - 1);
        }

        return dp[weightsSize][cap];
    }
}
