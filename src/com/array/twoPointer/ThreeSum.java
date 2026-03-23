package com.array.twoPointer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
    public static void main(String[] args) {
        int arr[] = {0, 0, 0, 0};
        List<List<Integer>> ans = threeSum(arr);
        System.out.println(ans);
    }

    private static List<List<Integer>> threeSum(int[] nums){
        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        int i = 0;
        while(i < n - 2){
            while(i != 0 && i < n && nums[i] == nums[i-1]) i++;
            if(i == n) break;
            int j = i + 1, k = n - 1;
            int tarDown = -nums[i];
            while(j < k){
                while(j != i + 1 && nums[j] == nums[j - 1] && j < k)j++;
                if(j == k) continue;
                if(nums[j] + nums[k] < tarDown){
                    j++;
                } else if(nums[j] + nums[k] > tarDown){
                    k--;
                } else {
                    List<Integer> list = new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[j]);
                    list.add(nums[k]);
                    ans.add(list);
                    j++;
                }
            }
            i++;
        }
        return ans;
    }
}
