package com.array.sorting;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MinUnique {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 2, 3, 7};
        int cnt = func(arr, arr.length);
        System.out.println(cnt);
    }

    private static int func(int[] nums, int n){
        Arrays.sort(nums);
        int arr[] = new int[n];
        int cnt = 0;

        for(int i = 0; i < n; i++){
            arr[i] = nums[i];
        }

        Map<Integer, Integer> map = new HashMap<>();
        map.put(nums[0], 0);
        for(int i = 1; i < n; i++){
            if(nums[i] == nums[i - 1] || map.containsKey(nums[i])){
                nums[i] = nums[i-1] + 1;
            }
            map.put(nums[i], i);
            cnt += nums[i] - arr[i];
        }
        for(int ele: nums){
            System.out.print(ele + " ");
        }
        System.out.println();
        for(int ele: arr){
            System.out.print(ele + " ");
        }
        System.out.println();
        return cnt;
    }
}
