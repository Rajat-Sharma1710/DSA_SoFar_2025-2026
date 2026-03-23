package com.bitManipulation;

public class SumOfXorOfSubsets {
    static int sum = 0;
    public static void main(String[] args) {
        int[] arr = {1, 3};
        sumOfXorSubsets(arr, 0, 0);
        System.out.println(sum);
    }

    private static void sumOfXorSubsets(int[] arr, int st, int prevXor){
        if(st == arr.length){
            sum += prevXor;
            return;
        }

        sumOfXorSubsets(arr, st + 1, prevXor);

        prevXor ^= arr[st];
        sumOfXorSubsets(arr, st + 1, prevXor);

        prevXor ^= arr[st];
    }
}
