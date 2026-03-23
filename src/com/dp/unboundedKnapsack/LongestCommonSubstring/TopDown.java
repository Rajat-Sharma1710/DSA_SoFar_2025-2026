package com.dp.unboundedKnapsack.LongestCommonSubstring;

public class TopDown {
    public static void main(String[] args) {
        String s1 = "ABCDGH";
        String s2 = "ACDGHR";
        int ans = findLCSubstring(s1, s2, s1.length(), s2.length());
        System.out.println(ans);
    }

    private static int findLCSubstring(String s1, String s2, int len1, int len2){
        int[][] dp = new int[len1 + 1][len2 + 1];
        int max = Integer.MIN_VALUE;
        for(int i = 0; i <= len1; i++){
            for(int j = 0; j <= len2; j++){
                if(i == 0 || j == 0){
                    dp[i][j] = 0;
                } else {
                    if(s1.charAt(i - 1) == s2.charAt(j - 1)){
                        dp[i][j] = dp[i - 1][j - 1] + 1;
                    } else {
                        dp[i][j] = 0;
                    }
                    max = Math.max(max, dp[i][j]);
                }
            }
        }
        return max;
    }
}
