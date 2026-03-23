package com.neetcode150.arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MinimumWindowSubstring {
    public static void main(String[] args) {
        String s = "ADOBECODEBANC";
        String t = "ABC";

        int min = mws(s, t);
        System.out.println(min);
    }

    private static int mws(String s, String t) {
        int n = s.length();
        int m = t.length();

        int i = 0, j = 0;
        Map<Character, Integer> map = new HashMap<>();
        Map<Character, Integer> freqMap = new HashMap<>();
        int total = 0;
        int min = Integer.MAX_VALUE;
        for(char ch: t.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
            freqMap.put(ch, freqMap.getOrDefault(ch, 0) + 1);
            total++;
        }

        while(j < n) {
            char ch = s.charAt(j);
            if(freqMap.containsKey(ch)) {
                freqMap.put(ch, freqMap.get(ch) - 1);
                if(freqMap.get(ch) >= 0) {
                    total--;
                }
            }

            while(total == 0) {
                min = Math.min(min, j - i + 1);
                char ch1 = s.charAt(i);

                if(map.containsKey(ch1)) {
                    freqMap.put(ch1, freqMap.get(ch1) + 1);
                    if(freqMap.get(ch1) > 0) {
                        total++;
                    }
                }
                i++;
            }
            j++;
        }

        return min;
    }
}
