package com.neetcode150.heapsAndPQ;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class ReorganizeStrings {
    public static void main(String[] args) {
        String s = "aab";
        String res =reorganizeString(s);
        System.out.println(res);
    }

    public static String reorganizeString(String s) {
        int n = s.length();
        int[] freqArr = new int[26];

        for(int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            freqArr[ch - 'a']++;
             if(freqArr[ch - 'a'] > n / 2f) return "";
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>((p1, p2) ->
                Integer.compare(p2.freq, p1.freq));

        for(int i = 0; i < 26; i++) {
            if(freqArr[i] > 0) {
                pq.add(new Pair((char)(i + 'a'), freqArr[i]));
            }
        }

        StringBuilder sb = new StringBuilder();
        List<Pair> list;

        while(!pq.isEmpty()) {
            int cycle = 2;
            list = new ArrayList<>();
            while(cycle-- > 0 && !pq.isEmpty()) {
                Pair p = pq.poll();
                sb.append(p.ch);

                if(p.freq > 1) {
                    p.freq--;
                    list.add(p);
                }
            }
//            if(list.size() == 1 && pq.isEmpty()) {
//                if(list.get(0).freq > 1) return "";
//            }
            pq.addAll(list);
        }

        return sb.toString();
    }
}

class Pair {
    char ch;
    int freq;
    public Pair(char ch, int freq) {
        this.ch = ch;
        this.freq = freq;
    }
}
