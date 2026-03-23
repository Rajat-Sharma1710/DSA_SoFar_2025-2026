package com.neetcode150.arrays;

import java.util.Arrays;

public class PermutationInString {
    public static void main(String[] args) {
        String s1 = "ab";
        String s2 = "eidbaooo";

        char[] ch1 = s1.toCharArray();
        Arrays.sort(ch1);
        s1 = Arrays.toString(ch1);

        ch1 = s2.toCharArray();
        Arrays.sort(ch1);
        s2 = Arrays.toString(ch1);



    }
}
