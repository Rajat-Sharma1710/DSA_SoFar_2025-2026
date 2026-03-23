package com.neetcode150;

public class Leetcode3234 {
    public static void main(String[] args) {
        String s = "1100101110";

        System.out.println(numberOfSubstrings(s));
    }

    public static int numberOfSubstrings(String s) {
        int n = s.length();

        int[] prefixOnes = new int[n];
        prefixOnes[0] = ((s.charAt(0) - '0') == '1') ? 1 : 0;

        for(int i = 1; i < n; i++) {
            prefixOnes[i] = prefixOnes[i - 1] + ((s.charAt(i) - '0') == 1 ? 1 : 0);
        }

        int res = 0;

        for(int i = 0; i < n; i++) {
            int one = 0, zero = 0;
            for(int j = i; j < n; j++) {
                one = prefixOnes[j] - ((i == 0) ? 0 : prefixOnes[i - 1]);
                zero = (j - i + 1) - one;

                if(zero * zero > one) {
                    j += (zero * zero - one) - 1;
                } else if(zero * zero == one){
                    res++;
                } else {
                    int diff = (int) Math.sqrt(one) - zero;
                    if(j + diff >= n) {
                        res += n - j - 1;
                    } else {
                        res += diff;
                    }

                    j += diff;
                }
            }
        }
        return res;
    }
}
