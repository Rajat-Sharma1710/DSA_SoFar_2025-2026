package com.array.slidingWindow.variableSW;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithoutRepeating {
    public static void main(String[] args) {
        String str = "BBBB";

        int ans = func(str);
        System.out.println(ans);
    }

    private static int func(String str) {
        Map<Character, Integer> map = new HashMap<>();
        int ans = 0;
        int len = str.length();
        int i = 0, j = 0;

        while(j < len){
            while(!map.isEmpty() && map.containsKey(str.charAt(j))){
                map.remove(str.charAt(i));
                i++;
            }

            // Put in Map....
            if(map.isEmpty() || !map.containsKey(str.charAt(j))){
                map.put(str.charAt(j), 1);
            }
            // Calculate result....
            ans = Math.max(ans, map.size());
            // Increment J....
            j++;
        }

        return ans;
    }

    private static int func1(String str) {
        Map<Character, Integer> map = new HashMap<>();
        int len = str.length();
        int i = 0, j = 0;
        int ans = -1;
        while(j < len){
            if(map.containsKey(str.charAt(j))){
                /*
                    If not removing from map, then only check the index
                 */
                if(map.get(str.charAt(j)) >= i) // if the char is behind i, no need to remove it as this is not part of our window
                    i = map.get(str.charAt(j)) + 1;
            }
            map.put(str.charAt(j), j);
            ans = Math.max(ans, j - i + 1);
            j++;
        }
        return ans;
    }
}
