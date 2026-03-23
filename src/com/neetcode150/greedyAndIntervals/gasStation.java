package com.neetcode150.greedyAndIntervals;

public class gasStation {
    public static void main(String[] args) {
        int[] gas = {5, 5, 1, 3, 4};
        int[] cost = {8, 1, 7, 1, 1};
        int res = canCompleteCircuit(gas, cost);

        System.out.println(res);
    }

    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int n = gas.length;

        int indx = -1;
        int max = -1;
        for(int i = 0; i < n; i++) {
            if(gas[i] >= cost[i]) {
                int maxGasLeft = gas[(i + n) % n] + gas[(i + 1 + n) % n] - cost[i];
                if(maxGasLeft > max) {
                    max = maxGasLeft;
                    indx = i;
                }
            }
        }

        if(indx == -1) return -1;

        int i = indx;
        int cnt = 0;
        int gasSoFar = gas[indx];
        while(cnt < n) {
            if(gasSoFar < cost[i]) return -1;
            gasSoFar = (gasSoFar + gas[(i + n + 1) % n]) - cost[i];
            cnt++;
            i = (i + 1) % n;
        }

        return indx;
    }
}
