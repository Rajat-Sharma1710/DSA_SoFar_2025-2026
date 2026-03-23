package com.array.slidingWindow.variableSW;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MinimumWindowSubstring {
    public static void main(String[] args) {
        String s = "aaabbbbbcdd";
        String t = "abcdd";

        int n = s.length();
        int m = t.length();

        String min = func(s, t, n, m);
        System.out.println(min);
    }

    /*
        Map's Key in :-
        Idea behind the logic is ->
            Positive - signifies that the character is required in window that number of times
            Negative - signifies that the character is present in extra amount that number of times
            Zero - signifies that the character is present in exact amount that is required in window
     */
    private static String func(String s, String t, int n, int m) {
        Map<Character, Integer> map = new HashMap<>();
        int cnt;
        int i, j = 0;
        int min = Integer.MAX_VALUE;
        String ans = "";
        for(i = 0; i < m; i++){
            map.put(t.charAt(i), map.getOrDefault(t.charAt(i), 0) + 1);
        }

        i = 0;

        cnt = map.size();
        while(j < n){
            if(map.containsKey(s.charAt(j))){
                map.put(s.charAt(j), map.get(s.charAt(j)) - 1);
                if(map.get(s.charAt(j)) == 0){
                    cnt--;
                }

                if(cnt == 0){
                    if(j - i + 1 < min){
                        min = j - i + 1;
                        ans = s.substring(i, j + 1);
                    }
                    // remove extra chars which are in -ve
                    while(i < j && map.containsKey(s.charAt(i)) && map.get(s.charAt(i)) <= 0){
                        if(map.get(s.charAt(i)) == 0){
                            if(cnt == 0){
                                if(j - i + 1 < min){
                                    min = j - i + 1;
                                    ans = s.substring(i, j + 1);
                                }
                            }
                            cnt++;
                        }
                        map.put(s.charAt(i), map.get(s.charAt(i)) + 1);
                        i++;
                    }
                    while(i < j && !map.containsKey(s.charAt(i))) i++;
                    if(cnt == 0){
                        if(j - i + 1 < min){
                            min = j - i + 1;
                            ans = s.substring(i, j + 1);
                        }
                    }
                }
                j++;
            } else {
                j++;
            }
        }
        return ans;
    }
}
