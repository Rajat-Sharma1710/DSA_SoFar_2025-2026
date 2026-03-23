package com.dp.unboundedKnapsack.LCS;

public class PrintLCS {
    public static void main(String[] args) {
        String s1 = "abcdghb";
        String s2 = "abedfhrb";
        int x = s1.length();
        int y = s2.length();
        String[][] dp = new String[x + 1][y + 1];

        for(int i = 0; i <= x; i++){
            for(int j = 0; j <= y; j++){
                if(i == 0 || j == 0){
                    dp[i][j] = "-1";
                } else {
                    if(s1.charAt(i - 1) == s2.charAt(j - 1)){
                        if(dp[i - 1][j - 1].equals("-1")){
                            dp[i][j] = String.valueOf(s1.charAt(i - 1));
                        } else {
                            dp[i][j] = dp[i - 1][j - 1] + s1.charAt(i - 1);
                        }
                    } else {
                        if(!dp[i - 1][j].equals("-1") && !dp[i][j - 1].equals("-1")){
                            if(dp[i - 1][j].length() >= dp[i][j - 1].length()){
                                dp[i][j] = dp[i - 1][j];
                            } else {
                                dp[i][j] = dp[i][j - 1];
                            }
                        } else if(dp[i - 1][j].equals("-1") && dp[i][j - 1].equals("-1")){
                            dp[i][j] = "-1";
                        } else if(dp[i - 1][j].equals("-1")){
                            dp[i][j] = dp[i][j - 1];
                        } else {
                            dp[i][j] = dp[i - 1][j];
                        }
                    }
                }
            }
        }
        System.out.println(dp[x][y]);
    }
}
