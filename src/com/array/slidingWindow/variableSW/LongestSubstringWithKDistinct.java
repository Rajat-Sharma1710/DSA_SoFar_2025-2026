package com.array.slidingWindow.variableSW;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithKDistinct {
    public static void main(String[] args) {
        String str = "aabacbebebe";
        int ans = func(str, 3);
        System.out.println(ans);
    }

    public static int func(String s, int k) {
        // code here
        Map<Character, Integer> map = new HashMap<>();

        int i = 0, j = 0;
        int len = s.length();
        int ans = -1;
        while(j < len){
            while(!map.isEmpty() && map.size() > k){
                if(map.get(s.charAt(i)) == 1){
                    map.remove(s.charAt(i));
                } else {
                    map.put(s.charAt(i), map.get(s.charAt(i)) - 1);
                }
                i++;
            }

            while(j < len && map.size() <= k){
                map.put(s.charAt(j), map.getOrDefault(s.charAt(j), 0) + 1);
                if(map.size() == k){
                    ans = Math.max(ans, j - i + 1);
                }
                j++;
            }
        }
        return ans;
    }
}
