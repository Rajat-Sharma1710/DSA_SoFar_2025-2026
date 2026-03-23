package com.neetcode150.graph;

import java.util.*;

public class WordLadder {
    public static void main(String[] args) {
        String beginWord = "hot";
        String endWord = "dog";
        List<String> wordList = Arrays.asList("hot","dog","dot");
        int res = ladderLength(beginWord, endWord, wordList);
        System.out.println(res);
    }

    public static int ladderLength(String beginWord, String endWord, List<String> wordList) {
        int n = beginWord.length();
        if(!wordList.contains(endWord)) return 0;
        Set<String> set = new HashSet<>(wordList);
        int len = wordList.size();
        Queue<String> que = new LinkedList<>();
        que.add(beginWord);
        int cnt = 0;
        while(!que.isEmpty()) {     // O(n)
            int size = que.size();
            boolean isPresent = false;
            while(size-- > 0) {
                String rem = que.poll();
                set.remove(rem);
                if(rem.equals(endWord)) {
                    isPresent = true;
                    break;
                }
                char[] chArr = rem.toCharArray();
                for(int i = 0; i < chArr.length; i++) {     // O(L)
                    char prev = chArr[i];
                    for(int j = 0; j < 26; j++) {           // O(26)
                        char ch = (char) ('a' + j);
                        if(ch != prev) {
                            chArr[i] = ch;
                            String str = new String(chArr);
                            if(set.contains(str)) {
                                que.add(str);
                            }
                        }
                    }
                    chArr[i] = prev;
                }
            }
            if(isPresent) break;
            if(que.isEmpty()) return 0;
            cnt++;
        }

        return cnt + 1;
    }
}
