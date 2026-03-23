package com.neetcode150.greedyAndIntervals;

public class JumpGame {
    public static void main(String[] args) {
        int[] nums = {1,2};
        boolean res = canJump(nums);
        System.out.println(res);
    }

    public static boolean canJump(int[] nums) {
        int n = nums.length;
        for(int i = 0; i < n - 2; i++) {
            int temp = i;
            while(temp != n - 1) {
                temp += nums[temp];
                if(nums[temp] == 0) break;
            }
            if(temp == n - 1) {
                return true;
            }
        }

        return false;
    }
}
