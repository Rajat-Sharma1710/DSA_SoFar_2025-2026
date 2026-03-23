package com.array.twoPointer;

public class ShortestSubarrayToBeRemoved {
    public static void main(String[] args) {
        int[] arr = {2,2,2,1,1,1};
        System.out.println(func(arr, arr.length));
    }

    private static int func(int[] arr, int n){
        int left = 0, right = n - 1;
        while(left < n - 1 && arr[left] <= arr[left + 1]) left++;
        while(right > 1 && arr[right] >= arr[right - 1]) right--;
        if(left == n - 1 || right == 0) return 0;
        int min = Math.min(right, n - left - 1);

        int i = 0, j = right;
        while(i <= left && j < n){
            if(arr[j] >= arr[i]){
                min = Math.min(min, j - i - 1);
                i++;
            } else {
                j++;
            }
        }
        return min;
    }
}
