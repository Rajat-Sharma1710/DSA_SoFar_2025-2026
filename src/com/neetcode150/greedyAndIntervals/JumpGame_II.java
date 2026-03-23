package com.neetcode150.greedyAndIntervals;

public class JumpGame_II {
    public static void main(String[] args) {
        int[] arr = {2,3,1,1,4};
        System.out.println(minJumps(arr));
    }

    private static int minJumps(int[] nums) {
        int n = nums.length;
        int max = nums[0];
        if(n == 1) return 0;
        int jumps = 1;
        int i = 1;
        while(i < n - 1) {
            int iniMax = max;
            while(i < n && i <= iniMax) {
                max = Math.max(max, i + nums[i]);
                i++;
            }
            jumps++;
            if(max >= n - 1) break;
        }
        return jumps;
    }
}
