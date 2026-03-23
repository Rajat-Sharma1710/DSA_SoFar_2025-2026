package com.neetcode150.backtracking;

import java.util.*;

public class WordBreak {
    public static void main(String[] args) {
        String s = "catsandog";
        List<String> wordDict = new ArrayList<>(Arrays.asList("cats", "cat", "sand", "dog", "and"));
        Set<String> set = new HashSet<>(wordDict);
        boolean res = wordBreak(s, set);

        System.out.println(res);
    }

    public static boolean wordBreak(String s, Set<String> set) {
        if(s.isEmpty()) {
            return true;
        }
        for(int i = 1; i <= s.length(); i++) {
            String sub = s.substring(0, i);

            if(set.contains(sub) && wordBreak(s.substring(i), set)) {
                return true;
            }
        }

        return false;
    }
}
