package com.array.slidingWindow.variableSW;

import java.util.HashMap;
import java.util.Map;

public class AllSubarrayWithSumK {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        int cnt = countSubarray(arr, 3);

        System.out.println(cnt);
    }

    // Using Prefix Sum
    private static int countSubarray(int[] arr, int k){
        Map<Integer, Integer> map = new HashMap<>();
        int cnt = 0;
        int sum = 0;
        int n = arr.length;
        map.put(0, 1);
        for(int i = 0; i < n; i++){
            sum += arr[i];

            if(map.containsKey(sum - k)){
                cnt += map.get(sum - k);
            }
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        return cnt;
    }
}
