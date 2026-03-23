package com.greedy;

import java.util.*;

public class GasStation {
    public static void main(String[] args) {
        String s = "bbcebab";
        int ans = minDeletions(s);
        System.out.println();
        System.out.println(ans);
    }

    public static int minDeletions(String s) {
        int n = s.length();
        int[] frq = new int[26];

        for(char ch: s.toCharArray()) {
            frq[ch - 'a']++;
        }

        Arrays.sort(frq);
        for(int ele: frq) {
            System.out.print(ele + " ");
        }
        int ans = 0;

        for(int i = 24; i >= 0; i--){
            if(frq[i] >= frq[i + 1]){
                int currFrq = frq[i];
                frq[i] = Math.max(frq[i + 1] - 1, 0);
                ans += currFrq - frq[i];
            }
        }
        return ans;
    }
}