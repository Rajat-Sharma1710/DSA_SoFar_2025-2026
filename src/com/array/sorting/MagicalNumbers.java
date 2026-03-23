package com.array.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MagicalNumbers {
    public static void main(String[] args) {
        List<Integer> arr = Arrays.asList(1,3,5,7);
        int[] ans = func(arr, arr.size());

        for(int ele: ans){
            System.out.print(ele + " ");
        }
    }

    private static int[] func(List<Integer> arr, int n){
        Collections.sort(arr);
        int i = 0, j = n - 1;
        int sum1 = 0;
        while(i < j){
            sum1 += Math.abs(arr.get(i) - arr.get(j));
            i++; j--;
        }

        i = 0;
        int sum2 = 0;
        while(i < n){
            sum2 += Math.abs(arr.get(i) - arr.get(i  + 1));
            i+=2;
        }

        int[] ans = new int[2];
        ans[0] = Math.max(sum1, sum2);
        ans[1] = Math.min(sum1, sum2);
        return ans;
    }
}
