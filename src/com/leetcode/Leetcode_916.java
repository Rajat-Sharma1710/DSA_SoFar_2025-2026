package com.leetcode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Leetcode_916 {
    public static void main(String[] args) {
        String[] words1 = {"amazon","apple","facebook","google","leetcode"};
        String[] words2 = {"lo","eo"};

        List<String> list = func(words1, words2);
        System.out.println(list);
    }

    private static List<String> func(String[] words1, String[] words2) {
        Map<Character, Integer> map2 = new HashMap<>();

        for(String word: words2){
            for(char ch: word.toCharArray()){
                map2.put(ch, map2.getOrDefault(ch, 0) + 1);
            }
        }
        List<String> ans = new ArrayList<>();
        Map<Character, Integer> map1;
        for(String word: words1){
            map1 = new HashMap<>();
            for(int i = 0; i < word.length(); i++){
                map1.put(word.charAt(i), map1.getOrDefault(word.charAt(i), 0) + 1);
            }
            boolean flag = true;
            for(Map.Entry<Character, Integer> entry: map2.entrySet()){
                if(!map1.containsKey(entry.getKey()) ||
                        (map1.containsKey(entry.getKey()) &&
                                map1.get(entry.getKey()) < entry.getValue())){
                    flag = false;
                    break;
                }
            }
            if(flag) ans.add(word);
        }
        return ans;
    }
}
