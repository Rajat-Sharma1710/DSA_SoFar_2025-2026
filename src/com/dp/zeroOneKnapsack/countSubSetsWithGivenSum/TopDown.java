package com.dp.zeroOneKnapsack.countSubSetsWithGivenSum;
public class TopDown {
    public static void main(String[] args) {
        int[] arr = {5, 2, 3, 10, 6, 8};
        int tar = 10;
        int ans = countSubsets(arr, tar);
        System.out.println(ans);
    }

    private static int countSubsets(int[] arr, int tar) {
        int[][] dp = new int[arr.length + 1][tar + 1];

        // when the elements are strictly >0, for 0 we need to handle it elseWhere
        for(int i = 0; i < dp.length; i++){
            for(int j = 0; j < dp[0].length; j++){
                if(i == 0){
                    dp[i][j] = 0;
                }
                if(j == 0){
                    dp[i][j] = 1;
                }
                if(i > 0 && j > 0) {
                    if (arr[i - 1] <= j) {
                        dp[i][j] = dp[i - 1][j] + dp[i - 1][j - arr[i - 1]];
                    } else {
                        dp[i][j] = dp[i - 1][j];
                    }
                }
            }
        }

//        for(int i = 0; i <= arr.length; i++){
//            for(int j = 0; j <= tar; j++){
//                System.out.print(dp[i][j] + " ");
//            }
//            System.out.println();
//        }
        return dp[arr.length][tar];
    }
}
