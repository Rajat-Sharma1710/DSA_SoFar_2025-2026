package com.dp.unboundedKnapsack.coinChange_I;

/*
    Total ways to make given sum with given coins
 */
public class Recursion {
    public static void main(String[] args) {
        int[] coins = {1, 2, 3};
        int ans = totalWays(coins, 4, 0, 0);
        System.out.println(ans);
    }

    private static int totalWays(int[] coins, int givenSum, int sumSoFar, int indx) {
        if(sumSoFar >= givenSum){
            if(sumSoFar == givenSum) return 1;
            else return 0;
        }
        if(indx == coins.length) return 0;

        return totalWays(coins, givenSum, sumSoFar + coins[indx], indx)
                + totalWays(coins, givenSum, sumSoFar, indx + 1);
    }


}
