package com.array.sorting;

import java.util.Arrays;

public class MinCostToEmptyArray {
    public static void main(String[] args) {
        int[] arr = {8, 0, 10};
        int ans = minCostToEmpty(arr, arr.length);
        System.out.println(ans);
    }

    private static int minCostToEmpty(int[] arr, int n){
        Arrays.sort(arr);
        int[] prefSum = new int[n];

        prefSum[0] = arr[0];
        int sum = arr[0];
        for(int i = 1; i < n; i++){
            prefSum[i] = prefSum[i-1] + arr[i];
            sum += prefSum[i];
        }
        return sum;
    }
}
