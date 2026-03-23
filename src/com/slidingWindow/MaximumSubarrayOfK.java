package com.slidingWindow;

public class MaximumSubarrayOfK {
    public static void main(String[] args) {
        int[] arr = {2, 5, 1, 8, 2, 9, 1};
        int k = 3;
        int sum = maxSum(arr, arr.length, k);
        System.out.println(sum);
    }

    private static int maxSum(int[] arr, int length, int k) {
        int i = 0, j = 0;
        int sum = 0;
        int max = Integer.MIN_VALUE;
        while(j < length){
            sum += arr[j];
            if(j - i + 1 < k){
                j++;
            } else if(j - i + 1 == k){
                max = Math.max(max, sum);
                sum -= arr[i];
                i++; j++;
            }
        }
        return max;
    }
}
