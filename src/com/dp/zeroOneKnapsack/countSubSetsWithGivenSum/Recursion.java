package com.dp.zeroOneKnapsack.countSubSetsWithGivenSum;

public class Recursion {
    static int cnt = 0;
    public static void main(String[] args) {
        int[] arr = {5, 2, 3, 10, 6, 8};
        int tar = 10;
        System.out.println(countSubsets(arr, tar, 0));
    }

    private static int countSubsets(int[] arr, int tar, int indx){
        if(indx == arr.length){
            return (tar == 0) ? 1 : 0;
        }

        if(arr[indx] <= tar)
            return countSubsets(arr, tar, indx + 1) +
                countSubsets(arr, tar - arr[indx], indx + 1);
        else
            return countSubsets(arr, tar, indx + 1);
    }
}
