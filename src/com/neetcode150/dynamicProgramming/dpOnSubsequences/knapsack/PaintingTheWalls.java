package com.neetcode150.dynamicProgramming.dpOnSubsequences.knapsack;

import java.util.Arrays;

public class PaintingTheWalls {
    public static void main(String[] args) {
        int[] cost = {2,3,4,3};
        int[] time = {1,2,2,1};
        int n = cost.length;
        int totalTime = Arrays.stream(time).sum();
        int res = minCostToPaint(cost, time, totalTime, n - 1, 0);
        System.out.println(res);
    }

    private static int minCostToPaint(int[] cost, int[] time, int tt, int indx, int waitingTime) {
        if(indx == 0) {
            if(waitingTime > 0) return 0;
            else return cost[0];
        }

        int paidService = cost[indx] + minCostToPaint(cost, time, tt - time[indx], indx - 1,
                (waitingTime > 0) ? waitingTime - 1 + time[indx] : waitingTime + time[indx]);
        int freeService = Integer.MAX_VALUE;
        if(waitingTime > 0) {
            freeService = minCostToPaint(cost, time, tt - 1, indx - 1, waitingTime - 1);
        }

        return Math.min(paidService, freeService);
    }
}
