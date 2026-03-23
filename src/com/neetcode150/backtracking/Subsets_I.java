package com.neetcode150.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Subsets_I {
    public static void main(String[] args) {
        int[] nums = {1,2,3};
        List<List<Integer>> list = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(list, new ArrayList<>(), nums, 0);
        System.out.println(list);
    }

    private static void backtrack(List<List<Integer>> list , List<Integer> tempList, int [] nums, int start){
        list.add(new ArrayList<>(tempList));
        for(int i = start; i < nums.length; i++){
            System.out.println("Adding the " + (i + 1) + "th element....");
            tempList.add(nums[i]);
            backtrack(list, tempList, nums, i + 1);
            System.out.println("Removing the " + (i + 1) + "th element....");
            tempList.remove(tempList.size() - 1);
        }
    }
}
