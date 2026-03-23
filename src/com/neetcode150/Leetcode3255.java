package com.neetcode150;

import java.util.Arrays;

public class Leetcode3255 {
    public static void main(String[] args) {
        int[] nums = {3, 4, 1, 2, 3, 4, 5, 3, 2};
        int k = 3;
        int[] res = resultsArray(nums, k);
        for(int ele: res) {
            System.out.print(ele + " ");
        }
    }

    public static int[] resultsArray(int[] nums, int k) {
        int n = nums.length;
        if(k == 1) return nums;

        int i = 0, j = i + 1;
        int[] res = new int[n - k + 1];
        Arrays.fill(res, -1);
        while(j < n) {
            if(nums[j] != nums[j - 1] + 1) {
                i = j;
            } else {
                if(j - i + 1 == k) {
                    res[i] = nums[j];
                    i++;
                }
            }
            j++;
        }

        return res;
    }
}
