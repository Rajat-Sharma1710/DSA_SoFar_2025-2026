package com.neetcode150.dynamicProgramming.fibonacciPattern;

public class HouseRobber {
    public static void main(String[] args) {
        int[] nums = {2, 7, 9, 3, 1};
        int ans = maxMoney(0, nums);
        System.out.println(ans);
    }

    private static int maxMoney(int indx, int[] nums) {
        if(indx >= nums.length) {
            return 0;
        }
        int robCurrent = nums[indx] + maxMoney(indx + 2, nums);
        int robNext = maxMoney(indx + 1, nums);

        return Math.max(robCurrent, robNext);
    }
}
