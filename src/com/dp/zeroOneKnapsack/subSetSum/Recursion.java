package com.dp.zeroOneKnapsack.subSetSum;

public class Recursion {
    public static void main(String[] args) {
        int[] arr = {3, 34, 4, 12, 5, 2};
        int tar = 13;
        boolean ans = subSetSum(arr, tar, 0);
        System.out.println(ans);
    }

    private static boolean subSetSum(int[] arr, int tar, int indx){
        if(indx == arr.length){
            return tar == 0;
        }
        if(tar < 0){
            return false;
        }

        if(arr[indx] > tar){
            return subSetSum(arr, tar, indx + 1);
        } else {
            return subSetSum(arr, tar, indx + 1) ||
                    subSetSum(arr, tar - arr[indx], indx + 1);
        }
    }
}
