package com.neetcode150.graph;

import java.util.*;

public class WordLadderII {
    public static void main(String[] args) {
        String beginWord = "hit";
        String endWord = "cog";
        List<String> wordList = Arrays.asList("hot","dot","dog","lot","log","cog");

        int n = beginWord.length();
        HashSet<String> set = new HashSet<>(wordList);
        List<List<String>> list = new ArrayList<>();
//        if(!wordList.contains(endWord)) return list;

        dfs(beginWord, endWord, set, new ArrayList<>(), list);
        System.out.println(list);
    }

    private static boolean dfs(String beginWord, String endWord, Set<String> set,
                     List<String> tempList, List<List<String>> res) {
        if(beginWord.equals(endWord)) {
            tempList.add(beginWord);
            if(res.isEmpty()) {
                res.add(new ArrayList<>(tempList));
                return true;
            } else {
                if(res.get(0).size() > tempList.size()) {
                    res.clear();
                    res.add(new ArrayList<>(tempList));
                } else if(res.get(0).size() == tempList.size()) {
                    res.add(new ArrayList<>(tempList));
                }
                return true;
            }
        }
        tempList.add(beginWord);
        set.remove(beginWord);
        char[] chArr = beginWord.toCharArray();
        for(int i = 0; i < chArr.length; i++) {
            char prev = chArr[i];
            for(int j = 0; j < 26; j++) {
                char ch = (char) ('a' + j);
                if(ch != prev) {
                    chArr[i] = ch;
                    String str = new String(chArr);
                    if(set.contains(str)) {
                        if(dfs(str, endWord, set, tempList, res)) break;
                    }
                }
            }
            chArr[i] = prev;
        }

        set.add(beginWord);
        tempList.remove(tempList.size() - 1);
        return false;
    }
}
