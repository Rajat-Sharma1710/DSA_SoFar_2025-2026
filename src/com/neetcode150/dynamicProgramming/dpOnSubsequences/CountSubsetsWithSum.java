package com.neetcode150.dynamicProgramming.dpOnSubsequences;

public class CountSubsetsWithSum {
    public static void main(String[] args) {
        int[] arr = {27, 0, 24, 26};
        int n = arr.length;
        int tar = 24;
        int ans = countSubsets(arr, n - 1, tar);
        System.out.println(ans);
    }

    private static int countSubsets(int[] nums, int indx, int tar) {
        // if(tar == 0) return 1;
        if(indx == 0) {
            if(tar == 0 && nums[0] == 0) return 2;
            if(tar == 0 || nums[0] == tar) return 1;
            else return 0;
        }

        int notTake = countSubsets(nums, indx - 1, tar);
        int take = 0;
        if(nums[indx] <= tar) {
            take =  countSubsets(nums, indx - 1, tar - nums[indx]);
        }

        return notTake + take;
    }
}
