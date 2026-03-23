package com.neetcode150.arrays;

import java.util.Arrays;

public class LongestConsecutiveSequence {
    public static void main(String[] args) {
        int[] nums = {9,1,4,7,3,-1,0,5,8,-1,6};
        int res = subsequence(nums);
        System.out.println(res);
    }

    private static int subsequence(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);

        int res = 0;
        int i = 0;
        int conse = 1;
        while(i < n - 1) {
            if(nums[i] == nums[i + 1]){
                i++;
                continue;
            }
            if(nums[i] == nums[i + 1] - 1) {
                conse++;
            } else {
                res = Math.max(res, conse);
                conse = 1;
            }
            i++;
        }

        res = Math.max(res, conse);
        return res;
    }
}
