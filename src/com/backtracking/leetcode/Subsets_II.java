package com.backtracking.leetcode;

import java.util.*;

public class Subsets_II {
    public static void main(String[] args) {
        int[] nums = {4,4,4,1,4};
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
//        func(nums, 0, new ArrayList<>(), ans);
        func(nums, 0, new ArrayList<>(), ans);
        System.out.println(ans);
    }

    private static void func(int[] nums, int indx, List<Integer> temp,
                      List<List<Integer>> ans) {
        ans.add(new ArrayList<>(temp));
        for (int i = indx; i < nums.length; i++) {
            if (i != indx && nums[i] == nums[i - 1]) continue;
            temp.add(nums[i]);
            func(nums, i + 1, temp, ans);
            temp.remove(temp.size() - 1);
        }
    }
}
