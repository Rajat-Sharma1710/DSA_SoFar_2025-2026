package com.array.twoPointer;

import java.util.Arrays;

public class ThreeSumClosest {
    public static void main(String[] args) {
        int[] arr = {-5,-5,-4,0,0,3,3,4,5};
        System.out.println(func(arr, arr.length, -2));
    }

    private static int func(int[] nums, int n, int target){
        int min = Integer.MAX_VALUE;
        int ans = 0;
        int remTar = 0;
        int sum = 0;
        Arrays.sort(nums);
        for(int i = 0; i < n - 2; i++){
            int j = i + 1, k = n - 1;
            while(j < k){
                sum= nums[i] + nums[j] + nums[k];
                if(Math.abs(target - sum) < Math.abs(target - min)){
                    min = sum;
                }
                if(sum < target){
                    j++;
                } else if(sum > target){
                    k--;
                } else {
                    j++;
                }
            }
        }
        return min;
    }
}
