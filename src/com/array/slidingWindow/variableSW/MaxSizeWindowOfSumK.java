package com.array.slidingWindow.variableSW;

import java.util.HashMap;
import java.util.Map;

public class MaxSizeWindowOfSumK {
    public static void main(String[] args) {
        int[] arr = {-5, 8, -14, 2, 4, 12};
        int ans = func(arr, arr.length, -5);
        System.out.println(ans);
    }

    private static int func(int[] arr, int n, int k){
        Map<Integer, Integer> map = new HashMap<>();
        int max = Integer.MIN_VALUE;
        int sum = 0;
        for(int i = 0; i < n; i++){
            sum += arr[i];
            if(sum == k){
                max = Math.max(max, i + 1);
            }
            if(!map.isEmpty() && map.containsKey(sum - k)){
                max = Math.max(max, i - map.get(sum - k));
            }

            if(!map.containsKey(sum))
                map.put(sum, i);
        }
        return max;
    }
}
