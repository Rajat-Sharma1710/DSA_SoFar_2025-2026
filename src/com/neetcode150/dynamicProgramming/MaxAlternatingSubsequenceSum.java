package com.neetcode150.dynamicProgramming;

public class MaxAlternatingSubsequenceSum {
    static int max = 0;
    public static void main(String[] args) {
        int[] nums = {4,2,5,3};
        int n = nums.length;
        maxAltSum(0, nums, true, 0);
        System.out.println(max);
    }

    private static void maxAltSum(int indx, int[] nums, boolean flag, int currentAltSum) {
        max = Math.max(max, currentAltSum);
        if(indx == nums.length) {
            return;
        }

        maxAltSum(indx + 1, nums, !flag, (flag) ? currentAltSum + nums[indx]
                : currentAltSum - nums[indx]);
        maxAltSum(indx + 1, nums, flag, currentAltSum);
    }
}
