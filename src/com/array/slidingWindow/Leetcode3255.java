package com.array.slidingWindow;

public class Leetcode3255 {
    public static void main(String[] args) {
        int[] arr = {3, 2, 3, 2, 3, 2};
        int n = arr.length;

        int[] ans = func(arr, n, 2);
        System.out.print("Answer array is -> [");
        for(int ele: ans){
            System.out.print(ele + ", ");
        }
        System.out.println("]");
    }

    private static int[] func(int[] arr, int n, int k) {
        int[] ans = new int[n - k + 1];
        for(int i = 0; i <= n - k; i++){
            boolean flag = false;
            for(int j = i; j < i + k; j++){
                if(j != i + k - 1 && (arr[j] > arr[j + 1] || arr[j] + 1 != arr[j + 1])){
                    ans[i] = -1;
                    flag = true;
                    break;
                }
            }
            if(!flag){
                ans[i] = arr[i + k - 1];
            }
        }
        return ans;
    }
}
