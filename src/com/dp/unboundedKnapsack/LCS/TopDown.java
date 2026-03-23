package com.dp.unboundedKnapsack.LCS;

public class TopDown {
    public static void main(String[] args) {
        String x = "abac";
        String y = "cab";

        int ans = lcs(x, y, x.length(), y.length());
        System.out.println(ans);
    }

    private static int lcs(String x, String y, int len1, int len2) {
        int[][] dp = new int[len1 + 1][len2 + 1];

        for(int i = 0; i <= len1; i++){
            for(int j = 0; j <= len2; j++){
                if(i == 0 || j == 0){
                    dp[i][j] = 0;
                } else {
                    if(x.charAt(i - 1) == y.charAt(j - 1)){
                        dp[i][j] = 1 + dp[i - 1][j - 1];
                    } else{
                        dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                    }
                }
            }
        }
        for(int i = 0; i < dp.length; i++){
            for(int j = 0; j < dp[0].length; j++){
                System.out.print(dp[i][j] + " ");
            }
            System.out.println();
        }
        return dp[len1][len2];
    }
}
