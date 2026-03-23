package com.array;

import java.util.Arrays;

public class NextPermutation {
    public static void main(String[] args) {
        int nums[] = {1, 1, 5};
        nextPermutation(nums);

        for(int ele: nums)
            System.out.print(ele + " ");
    }
    private static void nextPermutation(int[] nums){
        int n = nums.length;
        boolean flag = false;
        for(int i = n - 1; i > 0; i--){
            if(nums[i] > nums[i - 1]){
                int temp = nums[i - 1];
                nums[i - 1] = nums[n - 1];
                nums[n - 1] = temp;
                reverse(nums, i, n-1);
                flag = true;
                break;
            }
        }
        if(!flag){
            Arrays.sort(nums);
        }
    }

    private static void reverse(int[] nums, int i, int j){
        while(i < j){
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++; j--;
        }
    }
}
