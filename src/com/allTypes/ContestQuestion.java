package com.allTypes;

import java.util.*;

public class ContestQuestion {
    public static void main(String[] args) {
        String[] words = {"em","pe","mp","ee","pp","me","ep","em","em","me"};
        int ans = longestPalindrome(words);
        System.out.println(ans);
    }
    public static int longestPalindrome(String[] words) {
        HashMap<String, Integer> map = new HashMap<>();

        for(String word: words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        int cnt = 0;
        boolean isOdd = false;
        for(Map.Entry<String, Integer> entry: map.entrySet()) {
            String word = entry.getKey();
            int freq = entry.getValue();

            char[] arr = new char[2];
            arr[0] = word.charAt(1);
            arr[1] = word.charAt(0);
            String rev = new String(arr);

            if(arr[0] != arr[1]) {
                if(map.containsKey(rev)) {
                    cnt += Math.min(freq, map.get(rev));
                    // concurrent Modification if remove key
                    map.put(rev, 0);
                }
            } else {
                cnt += (freq / 2);
                // if suppose we got 3 gg and then encounter 2 pp
                // that means if at any time isOdd = true and later freq % 2 != 1
                // still it should be true
                isOdd = (((freq % 2) == 1) || isOdd);
            }
        }

        cnt = cnt * 4;
        if(isOdd) {
            cnt += 2;
        }
        return cnt;
    }
}
