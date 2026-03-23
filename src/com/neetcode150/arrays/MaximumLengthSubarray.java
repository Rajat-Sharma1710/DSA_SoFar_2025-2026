package com.neetcode150.arrays;
import java.util.HashMap;
import java.util.Map;

public class MaximumLengthSubarray {
    public static void main(String[] args) {
        int[] arr = {10, 5, 2, 7, 1, -10};
        System.out.println(longestSubarray(arr, 15));
    }

    public static int longestSubarray(int[] arr, int k) {
        // code here
        int n = arr.length;
        int[] pref = new int[n];
        pref[0] = arr[0];

        for(int i = 1; i < n; i++) {
            pref[i] = pref[i - 1] + arr[i];
        }

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int max = -1;

        for(int i = 0; i < n; i++) {
            if(map.containsKey(pref[i])) continue;
            int find = pref[i] - k;
            if(map.containsKey(find)) {
                int val = map.get(pref[i] - k);
                max = Math.max(max, (i - val));
            }

            map.put(pref[i], i);
        }

        return max;
    }
}
