package com.dp.unboundedKnapsack.LCS;

public class Recursion {
    public static void main(String[] args) {
        String x = "abcdghddb";
        String y = "abedfhrbdb";

        int ans = lcs(x, y, x.length() - 1, y.length() - 1);
        System.out.println(ans);
    }

    private static int lcs(String x, String y, int xIndx, int yIndx){
        if(xIndx < 0 || yIndx < 0) return 0;
        if(x.charAt(xIndx) == y.charAt(yIndx)){
            return 1 + lcs(x, y, xIndx - 1, yIndx - 1);
        } else {
            return Math.max(lcs(x, y, xIndx, yIndx - 1), lcs(x, y, xIndx - 1, yIndx));
        }
    }
}
