package com.dp.unboundedKnapsack.LongestCommonSubstring;

public class Intutive {
    public static void main(String[] args) {
        String s1 = "ABCDGH";
        String s2 = "ACDGHR";

        findLCSubstring(s1, s2, s1.length(), s2.length());
    }

    private static void findLCSubstring(String s1, String s2, int l1, int l2) {

        for(int i = 0; i < l1; i++){
            for(int j = i; j < l1; j++){
                System.out.print(s1.substring(i, j + 1) + " ");
            }
        }
        System.out.println();
        for(int i = 0; i < l2; i++){
            for(int j = i; j < l2; j++){
                System.out.print(s2.substring(i, j + 1) + " ");
            }
        }

        // find the longest common substring from both the substrings set...
    }
}
