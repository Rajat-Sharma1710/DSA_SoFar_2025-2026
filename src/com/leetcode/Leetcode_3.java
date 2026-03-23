package com.leetcode;

import java.util.HashMap;
import java.util.Map;

public class Leetcode_3 {
    public static void main(String[] args) {
        String s = "tmmzuxt";
        int res = lengthOfLongestSubstring(s);
        System.out.println(res);
    }

    public static int lengthOfLongestSubstring(String s) {
        int n = s.length();
        if(n == 0) return 0;
        if(n == 1) return 1;
        Map<Character, Integer> map = new HashMap<>();
        int I = 0, j = 0; int max = 0;
        while(j < n) {
            if(map.containsKey(s.charAt(j))) {
                I = Math.max(I, map.get(s.charAt(j)) + 1);
            }

            map.put(s.charAt(j), j);
            j++;
            max = Math.max(max, j - I);
        }

        return max;
    }
}
