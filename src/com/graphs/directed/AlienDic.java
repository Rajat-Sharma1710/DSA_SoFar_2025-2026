package com.graphs.directed;

import java.util.*;

public class AlienDic {
    public static void main(String[] args) {
        String[] words = {"ab", "cd", "ef", "ad"};
        String res = findOrder(words);
        System.out.println(res);
    }

    public static String findOrder(String[] words) {
        // code here
        Map<Character, Integer> map = new HashMap<>();
        Map<Integer, Character> revMap = new HashMap<>();
        int cnt = 0;
        for(String s: words) {              // O(w * w[i])
            for(char ch: s.toCharArray()) {
                if(!map.containsKey(ch)) {
                    map.put(ch, cnt);
                    revMap.put(cnt, ch);
                    cnt++;
                }
            }
        }

        int v = map.size();
        if(v == 1) return String.valueOf(words[0].charAt(0));
        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();
        for(int i = 0; i < v; i++) {           // O(26)
            adjList.add(new ArrayList<>());
        }


        int n = words.length;
        for(int i = 0; i < n - 1; i++) {         // O(w * w[i])
            String w1 = words[i];
            String w2 = words[i + 1];
            boolean areDiff = false;

            for(int j = 0; j < Math.min(w1.length(), w2.length()); j++) {
                if(w1.charAt(j) != w2.charAt(j)) {
                    areDiff = true;
                    int val1 = map.get(w1.charAt(j));
                    int val2 = map.get(w2.charAt(j));
                    adjList.get(val1).add(val2);
                    break;
                }
            }
            // Invalid order
            if(w1.length() > w2.length() && !areDiff) return "";
        }


        int[] inOrder = new int[v];
        for(ArrayList<Integer> list: adjList) {
            for(int ele: list) {
                inOrder[ele]++;
            }
        }

        Queue<Integer> que = new LinkedList<>();
        for(int i = 0; i < v; i++) {
            if(inOrder[i] == 0) que.add(i);
        }
        // Invalid order
        if(que.isEmpty()) {
            return "";
        }

        int[] ans = new int[v];
        cnt = 0;

        while(!que.isEmpty()) {
            int out = que.poll();
            ans[cnt++] = out;

            for(int node: adjList.get(out)) {
                inOrder[node]--;
                if(inOrder[node] == 0) {
                    que.add(node);
                }
            }
        }

        if(cnt < v) return "";
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < v; i++) {
            char ch = revMap.get(ans[i]);
            sb.append(ch);
        }

        return sb.toString();
    }
}
