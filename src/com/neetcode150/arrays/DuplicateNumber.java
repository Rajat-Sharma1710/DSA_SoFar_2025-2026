package com.neetcode150.arrays;

public class DuplicateNumber {
    public static void main(String[] args) {
        int[] nums = {1, 3, 4, 2, 2};
        int ans = findDuplicate(nums);

        System.out.println(ans);
    }

    public static int findDuplicate(int[] nums) {
        int n = nums.length;

        for(int i = 0; i < n; i++) {
            while(nums[i] != i + 1) {
                int correctPos = nums[i] - 1;
                if(nums[correctPos] == nums[i]) return nums[i];
                else swap(nums, i, correctPos);
            }
        }

        return -1;
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
