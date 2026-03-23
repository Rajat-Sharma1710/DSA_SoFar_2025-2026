package com.neetcode150.dynamicProgramming.dpOnSubsequences;

public class SubsetSumK {
    public static void main(String[] args) {
        int[] arr = {3, 34, 4, 12, 5, 2};
        int tar = 9;
        int n = arr.length;
        boolean res = subsetSum(arr, n, n - 1, tar);
        System.out.println(res);
    }

    private static boolean subsetSum(int[] arr, int n, int indx, int target) {
        if(target == 0) return true;
        if(indx == 0) return arr[0] == target;

        boolean notTake = subsetSum(arr, n, indx - 1, target);
        boolean take = false;
        if(arr[indx] <= target) {
            take = subsetSum(arr, n, indx - 1, target - arr[indx]);
        }

        return notTake | take;
    }
}
