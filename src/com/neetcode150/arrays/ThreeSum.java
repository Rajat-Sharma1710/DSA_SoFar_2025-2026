package com.neetcode150.arrays;

import java.util.*;

public class ThreeSum {
    public static void main(String[] args) {
        int[] arr = {-1,0,1,2,-1,-4};
        List<List<Integer>> res = threeSum(arr);
        System.out.println(res);
    }

    private static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        int n = nums.length;

        Arrays.sort(nums);
        for(int i = 0; i < n - 2; i++) {
            int j = i + 1;
            int k = n - 1;
            if(i > 0 && nums[i] == nums[i - 1]) continue;
            while(j < k){
                if(nums[i] + nums[j] + nums[k] == 0) {
                    res.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    while(j < k && nums[j] == nums[j + 1]) j++;
                    while(k > j && nums[k] == nums[k - 1]) k--;
                    j++; k--;
                } else if(nums[i] + nums[j] + nums[k] < 0) {
                    j++;
                } else {
                    k--;
                }
            }

        }

        return res;
    }
}
