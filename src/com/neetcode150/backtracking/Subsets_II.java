package com.neetcode150.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Subsets_II {
    public static void main(String[] args) {
        int[] nums = {1,2,2};
        List<List<Integer>> list = new ArrayList<>();
        Arrays.sort(nums);
        func(nums, 0, nums.length, new ArrayList<>(), list);
        System.out.println(list);
    }

    private static void func(int[] nums, int indx, int n, List<Integer> list,
                      List<List<Integer>> res) {
        if(indx == n) {
            res.add(new ArrayList<>(list));
            return;
        }

        list.add(nums[indx]);
        func(nums, indx + 1, n, list, res);
        int next = indx + 1;

        list.remove(list.size() - 1);
        while(next < n && nums[next] == nums[next - 1]) next++;

        func(nums, next, n, list, res);
    }
}
